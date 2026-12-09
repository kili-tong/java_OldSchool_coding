package unit1;

/**
 * Unit 1 · 第 1 题：两数之和
 *
 * <p>题目：实现 add 方法，返回两个整数相加的结果。
 *
 * <p>考察点：
 * <ul>
 *   <li>方法的基本写法：返回值类型 + 方法名 + 参数列表 + 方法体</li>
 *   <li>int 数据类型、算术运算符 +、return 语句</li>
 * </ul>
 *
 * <p>提示：这个方法的正确答案只有一行。
 */
public class Exercise01 {

    public int add(int a, int b) {
        // TODO: 删掉下面这行，写上你的实现
        throw new UnsupportedOperationException("TODO: 实现 add 方法");
    }

    /**
     * 这个 main 和判题无关，只是给你自己手动跑一下看着玩。
     *
     * <p>注意两点：
     * <ul>
     *   <li>main 必须写在 {@code class Exercise01 { ... }} 这对大括号的里面</li>
     *   <li>add 是实例方法（没有 static），静态的 main 里要用对象去调用：new Exercise01().add(1, 2)</li>
     * </ul>
     *
     * <p>跑法：在 IntelliJ 里点这个方法左边的绿色三角；或者在项目根目录执行
     * {@code javac -d build/tmp src/unit1/Exercise01.java} 然后
     * {@code java -cp build/tmp unit1.Exercise01}。
     */
    public static void main(String[] args) {
        Exercise01 exercise = new Exercise01();
        int result = exercise.add(1, 2);
        System.out.println(result);
    }
}
