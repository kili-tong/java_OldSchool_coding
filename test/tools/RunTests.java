package tools;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.engine.JupiterTestEngine;
import org.junit.platform.engine.ConfigurationParameters;
import org.junit.platform.engine.DiscoveryFilter;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.EngineDiscoveryRequest;
import org.junit.platform.engine.EngineExecutionListener;
import org.junit.platform.engine.ExecutionRequest;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestEngine;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.TestSource;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.engine.support.descriptor.ClassSource;

/**
 * 判题器（命令行入口）。
 *
 * 它做三件事：
 * 1. 在自己的 classpath 上找出所有以 Test 结尾的测试类；
 * 2. 交给 JUnit 5 运行；
 * 3. 把结果打印成一行一条的通过 / 失败清单。
 *
 * 平时写作业不需要打开这个文件。等你想知道"JUnit 到底怎么找到并执行测试"时，再回来读。
 */
public final class RunTests {

    private static final boolean COLOR = System.getenv("NO_COLOR") == null;
    private static final String RESET = color("\u001B[0m");
    private static final String RED = color("\u001B[31m");
    private static final String GREEN = color("\u001B[32m");
    private static final String YELLOW = color("\u001B[33m");
    private static final String DIM = color("\u001B[2m");

    /** 设置了环境变量 NO_COLOR 时，不输出颜色控制字符。 */
    private static String color(String ansiCode) {
        return COLOR ? ansiCode : "";
    }

    /** 让同一个类里的测试按方法名字母序执行，便于对照阅读。 */
    private static final ConfigurationParameters CONFIG = new ConfigurationParameters() {
        private final Map<String, String> values = Map.of(
                "junit.jupiter.testmethod.order.default",
                "org.junit.jupiter.api.MethodOrderer$MethodName");

        @Override
        public Optional<String> get(String key) {
            return Optional.ofNullable(values.get(key));
        }

        @Override
        public Optional<Boolean> getBoolean(String key) {
            return get(key).map(Boolean::parseBoolean);
        }

        @Override
        public int size() {
            return values.size();
        }
    };

    private static int passed;
    private static int failed;
    private static final List<String> failures = new ArrayList<>();

    public static void main(String[] args) {
        List<Class<?>> testClasses = findTestClasses(args);
        if (testClasses.isEmpty()) {
            System.out.println("没有找到任何测试类（*Test.class）。");
            System.out.println("命令行用法: ./run-tests.sh [包名或测试类名]");
            System.out.println("如果你是在 IntelliJ 里直接运行这个 main：先 Build 一次项目，");
            System.out.println("或者更省事——直接在终端跑 ./run-tests.sh。");
            System.exit(2);
        }

        long startedAt = System.currentTimeMillis();
        TestEngine engine = new JupiterTestEngine();
        List<DiscoverySelector> selectors = testClasses.stream()
                .map(DiscoverySelectors::selectClass)
                .collect(Collectors.toList());

        TestDescriptor root = engine.discover(discoveryRequest(selectors), UniqueId.forEngine(engine.getId()));
        engine.execute(new ExecutionRequest(root, new Reporter(), CONFIG));

        printSummary(System.currentTimeMillis() - startedAt, testClasses.size());
    }

    // ---------------------------------------------------------------- 发现测试类

    private static List<Class<?>> findTestClasses(String[] args) {
        String filter = args.length > 0 ? args[0] : null;
        List<String> classNames = new ArrayList<>();
        Set<String> seen = new HashSet<>();

        for (Path root : classpathDirectories()) {
            try (Stream<Path> files = Files.walk(root)) {
                for (Path file : files.filter(Files::isRegularFile).sorted().collect(Collectors.toList())) {
                    String relative = root.relativize(file).toString().replace(File.separatorChar, '/');
                    if (!relative.endsWith("Test.class") || relative.contains("$")) {
                        continue;
                    }
                    String className = relative.substring(0, relative.length() - ".class".length())
                            .replace('/', '.');
                    if (seen.add(className) && matches(className, filter)) {
                        classNames.add(className);
                    }
                }
            } catch (IOException ignored) {
                // classpath 里某些目录可能不可读，跳过即可
            }
        }

        classNames.sort(Comparator.naturalOrder());
        List<Class<?>> classes = new ArrayList<>();
        for (String className : classNames) {
            try {
                classes.add(Class.forName(className));
            } catch (Throwable t) {
                System.out.println(RED + "[加载失败] " + className + " -> " + t + RESET);
                failed++;
            }
        }
        return classes;
    }

    /** filter 为空时全部匹配；形如 unit1 的按包匹配；形如 unit1.Exercise01Test 的按类匹配。 */
    private static boolean matches(String className, String filter) {
        if (filter == null || filter.isBlank()) {
            return true;
        }
        return className.equals(filter)
                || className.startsWith(filter + ".")
                || className.startsWith(filter + "$");
    }

    private static List<Path> classpathDirectories() {
        String classpath = System.getProperty("java.class.path", "");
        Set<Path> directories = new HashSet<>();
        for (String entry : classpath.split(File.pathSeparator)) {
            if (entry.isBlank()) {
                continue;
            }
            Path path = Paths.get(entry).toAbsolutePath().normalize();
            if (Files.isDirectory(path)) {
                directories.add(path);
            }
        }
        return directories.stream().sorted().collect(Collectors.toList());
    }

    // ---------------------------------------------------------------- 驱动 JUnit

    private static EngineDiscoveryRequest discoveryRequest(List<DiscoverySelector> selectors) {
        return new EngineDiscoveryRequest() {
            @Override
            @SuppressWarnings("unchecked")
            public <T extends DiscoverySelector> List<T> getSelectorsByType(Class<T> selectorType) {
                return selectors.stream()
                        .filter(selectorType::isInstance)
                        .map(selector -> (T) selector)
                        .collect(Collectors.toList());
            }

            @Override
            public <T extends DiscoveryFilter<?>> List<T> getFiltersByType(Class<T> filterType) {
                return List.of();
            }

            @Override
            public ConfigurationParameters getConfigurationParameters() {
                return CONFIG;
            }
        };
    }

    private static final class Reporter implements EngineExecutionListener {

        @Override
        public void executionStarted(TestDescriptor descriptor) {
            if (descriptor.getUniqueId().getSegments().size() == 2) {
                System.out.println();
                System.out.println(YELLOW + classNameOf(descriptor) + RESET);
            }
        }

        @Override
        public void executionFinished(TestDescriptor descriptor, TestExecutionResult result) {
            if (descriptor.getType().isTest()) {
                report(descriptor, result);
            } else if (result.getStatus() != TestExecutionResult.Status.SUCCESSFUL) {
                // 整个测试类都没跑起来（例如静态初始化失败）
                failed++;
                String name = classNameOf(descriptor);
                failures.add(name);
                System.out.println(RED + "  [CLASS FAILED] " + name + RESET);
                System.out.println("      " + describe(result.getThrowable().orElse(null)));
            }
        }

        private void report(TestDescriptor descriptor, TestExecutionResult result) {
            String method = descriptor.getDisplayName().replaceFirst("\\(\\)$", "");
            if (result.getStatus() == TestExecutionResult.Status.SUCCESSFUL) {
                passed++;
                System.out.println(GREEN + "  [PASS] " + RESET + method);
                return;
            }

            Throwable throwable = result.getThrowable().orElse(null);
            failed++;
            failures.add(ownerOf(descriptor) + "." + method);
            System.out.println(RED + "  [FAIL] " + RESET + method);
            System.out.println("      " + describe(throwable));
            String location = locationOf(throwable);
            if (location != null) {
                System.out.println(DIM + "      " + location + RESET);
            }
        }
    }

    // ---------------------------------------------------------------- 输出辅助

    private static void printSummary(long elapsedMillis, int classCount) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < 60; i++) {
            line.append('-');
        }
        System.out.println();
        System.out.println(line);
        String verdict = failed == 0
                ? GREEN + "全部通过 🎉" + RESET
                : RED + "还有 " + failed + " 个没通过" + RESET;
        System.out.printf("%d 个测试类 | 通过 %d | 失败 %d | %.1f 秒 | %s%n",
                classCount, passed, failed, elapsedMillis / 1000.0, verdict);

        if (!failures.isEmpty()) {
            System.out.println();
            System.out.println("失败的用例：");
            for (String failure : failures) {
                System.out.println("  - " + failure);
            }
        }
        System.out.println();
        System.exit(failed == 0 ? 0 : 1);
    }

    private static String classNameOf(TestDescriptor descriptor) {
        TestSource source = descriptor.getSource().orElse(null);
        if (source instanceof ClassSource classSource) {
            return classSource.getClassName();
        }
        return descriptor.getDisplayName();
    }

    private static String ownerOf(TestDescriptor descriptor) {
        return descriptor.getParent()
                .map(RunTests::classNameOf)
                .orElse("?");
    }

    private static String describe(Throwable throwable) {
        if (throwable == null) {
            return "（没有异常信息）";
        }
        if (throwable instanceof UnsupportedOperationException) {
            return "还没开始写：" + throwable.getMessage();
        }
        String message = throwable.getMessage();
        if (message == null || message.isBlank()) {
            return throwable.getClass().getSimpleName();
        }
        return message;
    }

    /** 找到第一处"你自己的代码"，通常就是出题目的那个方法。 */
    private static String locationOf(Throwable throwable) {
        if (throwable == null) {
            return null;
        }
        for (StackTraceElement element : throwable.getStackTrace()) {
            String className = element.getClassName();
            if (className.startsWith("org.junit.")
                    || className.startsWith("java.")
                    || className.startsWith("jdk.")
                    || className.equals(RunTests.class.getName())
                    || className.endsWith("Test")
                    || !className.contains(".")) {
                continue;
            }
            return element.toString();
        }
        return null;
    }
}
