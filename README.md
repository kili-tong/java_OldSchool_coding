# Java 入门训练营

一个"自测式"的 Java 练习项目：**你写实现，JUnit 判对错**。

每个练习文件里都写好了题目和考察点，测试文件也早就写好了。你只管写代码，
跑一下就知道过没过——不用等我批改，也不用自己肉眼检查。

一共 5 个单元、25 道题、150 条断言，难度逐级上升。

## 三步开始

1. 用 IntelliJ 打开这个文件夹（File → Open，选 `java_OldSchool_coding` 这一层）
2. 打开 `src/unit1/Exercise01.java`，读注释里的题目，把 TODO 换成你的实现
3. 在终端里跑 `./run-tests.sh unit1`

全绿就去下一个单元。任何一道题的答案，都在 `solutions/` 里，但建议先自己写。

环境要求：JDK 17 或更高即可。不需要联网，不需要装任何东西。

## 目录结构

```
java_OldSchool_coding/
├── README.md                  你正在看的这份说明
├── run-tests.sh               判题：编译 + 跑测试
├── run-solutions.sh           用参考答案跑一遍（对答案 / 验证测试本身）
├── src/                       ★ 你写代码的地方
│   ├── unit1/                 变量、类型、运算符、方法
│   ├── unit2/                 分支与循环
│   ├── unit3/                 数组与字符串
│   ├── unit4/                 类、对象、封装、继承与多态
│   └── unit5/                 集合、Map、泛型、异常、Stream
├── test/                      ★ 判题代码（JUnit 5 测试，最好先别看）
│   ├── unit1 ... unit5/       每个单元对应的测试
│   └── tools/RunTests.java    命令行判题器
├── solutions/                 参考答案（结构同 src/，默认不参与编译）
└── lib/                       JUnit 5 的 jar，已经从本地 ~/.m2 拷好，不用联网
```

`src/` 和 `test/` 分开，是 Java 项目的标准做法：产品代码和测试代码分开放。
你以后进公司，看到的也基本是这个结构（只不过外面还会套一层 Maven 或 Gradle）。

## 怎么判题

### 方式一：在 IntelliJ 里点绿箭头（单题，最常用）

打开 `test/unit1/Exercise01Test.java`，方法名左边会有一个绿色小三角，
点它就跑这一个测试方法；点类名左边的三角就跑整个测试类。结果直接显示红/绿。

想一次跑掉全部 25 个测试类：打开 `test/tools/RunTests.java`，点 `main` 左边的绿色三角
（在 IDE 里可能要先 Build 一次项目；说找不到测试类的话就用下面的命令行方式，一定能跑）。

### 方式二：命令行（一次跑一批）

```bash
./run-tests.sh                        # 全部 5 个单元
./run-tests.sh unit3                  # 只跑 Unit 3
./run-tests.sh unit3.Exercise02Test   # 只跑某一个测试类
NO_COLOR=1 ./run-tests.sh             # 输出不带颜色（想粘贴到别处时用）
```

输出长这样：

```
unit1.Exercise01Test
  [PASS] add_returns_sum
  [FAIL] add_with_zero
      expected: <3> but was: <0>
      unit1.Exercise01.add(Exercise01.java:20)

------------------------------------------------------------
5 个测试类 | 通过 22 | 失败 3 | 0.2 秒 | 还有 3 个没通过
```

读法：

- `[FAIL]` 后面的方法名就是没过的用例
- `expected: <3> but was: <0>` 是期望值和你算出来的值
- 最后一行是你自己的代码位置（文件名 + 行号），直接跳过去改
- 还没开始写的方法，会显示"还没开始写：TODO: ..."，这是正常的

退出码：全过是 0，有失败是 1，编译失败是 2。以后想接 CI 也不用改脚本。

### 判题是怎么工作的

- `test/` 里的每个测试类都用 JUnit 5 写，方法是 `@Test` 注解标记的
- 测试里写死了正确答案，这叫**断言**：

```java
assertEquals(5, exercise.add(2, 3));        // 结果必须是 5
assertThrows(IllegalArgumentException.class, () -> exercise.factorial(-1));  // 必须抛这个异常
```

  你的实现和它对不上，这条用例就失败。同一道题通常有 3~9 条断言，
  分别覆盖正常值、边界值（0、负数、空数组、null）和异常情况。

- `test/tools/RunTests.java` 是命令行判题器：它扫描 classpath，
  找出所有 `*Test` 类，交给 JUnit 5 的引擎执行，再把结果整理成上面那种易读输出。
- `lib/` 里的 6 个 jar 是 JUnit 5.8.2（从 Maven 仓库拷好的）。
  不装 Maven 也能跑，所以直接放 jar 最省事。

顺便一提：每个测试方法都会重新 new 一个新的测试类实例，测试之间互不影响
（`Exercise04Test` 里用 `@BeforeEach` 清静态变量，就是这个道理）。

## 题目总览

### Unit 1 · 变量、数据类型、运算符、方法

| 题号 | 文件 | 内容 | 主要考察 |
| --- | --- | --- | --- |
| 1 | `Exercise01` | 两数之和 | 方法结构、返回值、`+` |
| 2 | `Exercise02` | 判断偶数 | `boolean`、取余 `%` |
| 3 | `Exercise03` | 三个数的最大值 | `if/else`、三元、比较 |
| 4 | `Exercise04` | 华氏转摄氏 | `double`、整数除法陷阱、`Math.round` |
| 5 | `Exercise05` | 判断闰年 | `&&`、`\|\|`、优先级、把规则翻译成表达式 |

### Unit 2 · 分支与循环

| 题号 | 文件 | 内容 | 主要考察 |
| --- | --- | --- | --- |
| 1 | `Exercise01` | 1 到 n 求和 | `for` 循环、累加、边界 |
| 2 | `Exercise02` | 阶乘 | 累乘、参数校验、`long` 与溢出 |
| 3 | `Exercise03` | 质数判断 | 循环 + 提前返回、`i*i <= n` |
| 4 | `Exercise04` | FizzBuzz | 多分支顺序、`StringBuilder` |
| 5 | `Exercise05` | 反转数字 | `while`、`%` 与 `/` 拆数字 |

### Unit 3 · 数组与字符串

| 题号 | 文件 | 内容 | 主要考察 |
| --- | --- | --- | --- |
| 1 | `Exercise01` | 数组求和 | 数组遍历、`null` 与空数组 |
| 2 | `Exercise02` | 数组最大值 | 卫语句、初始值怎么选 |
| 3 | `Exercise03` | 反转数组 | `new` 数组、下标映射、不改原数组 |
| 4 | `Exercise04` | 统计元音 | `length()`/`charAt()`、抽小方法 |
| 5 | `Exercise05` | 回文判断 | 双指针、`Character` 工具方法 |

### Unit 4 · 类与对象

| 题号 | 文件 | 内容 | 主要考察 |
| --- | --- | --- | --- |
| 1 | `Exercise01` | 银行账户 | 构造器、封装、两种异常的区别 |
| 2 | `Exercise02` | 矩形 | 多方法共享字段、重写 `toString` |
| 3 | `Exercise03` | 学生成绩 | 集合字段、空集合、`(double)` 转换 |
| 4 | `Exercise04` | 计数器 | `static` vs 实例字段 |
| 5 | `Exercise05` | 形状与多态 | 抽象类、继承、多态、`@Override` |

### Unit 5 · 集合、泛型、异常

| 题号 | 文件 | 内容 | 主要考察 |
| --- | --- | --- | --- |
| 1 | `Exercise01` | 挑出偶数 | `List`、泛型、自动装箱、不改原集合 |
| 2 | `Exercise02` | 统计词频 | `Map`、`getOrDefault` / `merge`、`split` |
| 3 | `Exercise03` | 去重排序 | `Set`、`TreeSet`、选对集合少写代码 |
| 4 | `Exercise04` | 解析正整数 | 异常、`try/catch`、包装并保留原因 |
| 5 | `Exercise05` | 泛型 `Pair` | 泛型类、`equals`/`hashCode` 约定 |

## 学习节奏建议

- 一道题给 15~30 分钟。想不出来很正常，想出来才有收益。
- 顺序：读题目和考察点 → 自己动手写 → 失败了看报错位置 → 还卡着就再看一遍考察点。
- 别边写边偷看测试文件。实在想知道"到底要什么行为"，去读 README 的题目总览，
  或者按你自己的理解写，让测试告诉你哪不对。
- 卡超过 30 分钟就看 `solutions/`，但看完**关掉它，自己默写一遍**。
- 每个单元 5 道题一起做完再对答案，比一题一对答案效果好。
- 写完之后，把 TODO 注释改写成你自己的话。能讲清楚，才算真懂。

## 参考答案

```bash
./run-solutions.sh            # 全部 5 个单元（应该 150 条全过）
./run-solutions.sh unit2      # 只看 Unit 2
```

`solutions/` 目录的结构和 `src/` 一模一样，直接对着看就行。

这些答案有不止一种写法（比如 Unit 5 第 3 题可以用 `TreeSet`，也可以用 Stream），
关键是结果和测试里写的一致。

## 自己加题（3 分钟）

判题器是自动扫描的，所以你加题不需要改任何配置，新建两个文件就行。

第一步，`src/unit6/MyExercise.java`：

```java
package unit6;

public class MyExercise {

    /** 题目：把字符串首字母变成大写。考察：String 的索引与拼接。 */
    public String capitalize(String text) {
        throw new UnsupportedOperationException("TODO: 实现 capitalize");
    }
}
```

第二步，`test/unit6/MyExerciseTest.java`：

```java
package unit6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MyExerciseTest {

    private final MyExercise exercise = new MyExercise();

    @Test
    void capitalize_makes_the_first_letter_uppercase() {
        assertEquals("Hello", exercise.capitalize("hello"));
    }
}
```

第三步：

```bash
./run-tests.sh unit6
```

常用的断言有这几个：

```java
assertEquals(expected, actual);                          // 相等
assertEquals(expected, actual, 0.001);                   // double 带误差
assertArrayEquals(new int[] {1, 2}, actual);             // 数组
assertTrue(condition); / assertFalse(condition);
assertNull(value); / assertNotNull(value);
assertThrows(IllegalArgumentException.class, () -> ...); // 会不会抛异常
```

## 进阶挑战（这些没有测试，自己出题自己判）

1. 打印九九乘法表（练习嵌套循环）
2. 猜数字小游戏（练习 `Scanner` 读取输入、`while` + `break`）
3. 用 Stream 把 Unit 5 的题全部重写一遍
4. 斐波那契数列，递归版和循环版各写一个，比较一下谁的效率高
5. 冒泡排序、选择排序（然后和 `Arrays.sort` 对答案）
6. 用 `Map` 做一个通讯录，支持增、删、改、查
7. 读一个文本文件，统计词频（`Files.readAllLines`），再按次数排序输出
8. 写一个 `Calculator`，支持加减乘除，除零时抛异常
9. 石头剪刀布，三局两胜
10. 把 `Pair` 升级成 `Triple<A, B, C>`
11. 自定义异常 `余额不足异常`，用在 Unit 4 第 1 题里
12. 写一个泛型容器 `Box<T>`，支持 `put`、`get`、`isEmpty`、`map`

## 常见坑清单

- `String` 比较内容要用 `equals`，`==` 比的是"是不是同一个对象"
- `int` 除法会丢掉小数：`5 / 2` 是 `2`，想得到 `2.5` 必须写成 `5 / 2.0`
- 数组下标从 0 开始，最长是 `length - 1`，越界会抛 `ArrayIndexOutOfBoundsException`
- 方法声明了返回类型就必须有 `return`（`void` 除外），所有分支都要覆盖到
- 循环里忘了改变量，或者条件永远成立，就是死循环（`Ctrl + C` 能停下来）
- `null` 上调用任何方法都会 `NullPointerException`，该判空就判空
- 重写了 `equals` 就一定要重写 `hashCode`，两个相等的对象 hashCode 必须一样
- `List` 里存的是对象不是基本类型，`List<Integer>` 存不了 `int`（自动装箱帮你兜着）
- 边遍历 `List` 边删除元素会出问题，用 `removeIf` 或者倒着遍历
- 抛异常时把原因带上：`throw new IllegalArgumentException("...", e)`，否则以后排查问题会很痛苦

## 什么时候换成 Maven / Gradle

现在这套（`javac` + `java` + 手写脚本 + `lib/` 放 jar）的好处是**零配置、零依赖、一定能跑**；
坏处是不够标准，`lib/` 里的 jar 也得跟着项目走。

等你把这 25 道题做完，想接触真实工程的时候：

1. 装 Maven 或 Gradle
2. 建 `pom.xml`，把 JUnit 5 加成 `test` 依赖
3. 目录改成 `src/main/java` 和 `src/test/java`
4. 用 `mvn test` 代替 `./run-tests.sh`
5. 那时候 `lib/` 和 `test/tools/RunTests.java` 都可以删掉了

`src/` 和 `test/` 分开这件事现在就已经做对了，迁移的时候基本只是挪位置。
