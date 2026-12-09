package unit3;

/**
 * Unit 3 · 第 4 题：统计元音字母
 *
 * <p>题目：实现 countVowels，统计字符串里 a、e、i、o、u（大小写都算）出现的次数。
 * 传入 null 时返回 0。
 *
 * <p>考察点：
 * <ul>
 *   <li>字符串的遍历：{@code text.length()} 和 {@code text.charAt(i)}</li>
 *   <li>char 和 String 的区别：'a' 是字符，"a" 是字符串，比较字符用 ==</li>
 *   <li>把"是不是元音"抽成一个独立的小方法，主方法会清爽很多</li>
 * </ul>
 *
 * <p>提示：可以写一个 private 方法 {@code boolean isVowel(char c)}，
 * 里面用 switch 或者 {@code "aeiouAEIOU".indexOf(c) >= 0}。
 */
public class Exercise04 {

    public int countVowels(String text) {
        // TODO: 删掉下面这行，写上你的实现
        throw new UnsupportedOperationException("TODO: 实现 countVowels 方法");
    }
}
