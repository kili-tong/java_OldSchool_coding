package unit3;

/**
 * Unit 3 · 第 5 题：回文判断
 *
 * <p>题目：实现 isPalindrome，判断字符串正着读和反着读是否一样。
 * 要求忽略大小写，并且忽略空格和标点符号。
 *
 * <p>例："level" 是；"A man, a plan, a canal: Panama" 是；"hello" 不是。
 * 空字符串算回文。传入 null 抛 IllegalArgumentException。
 *
 * <p>考察点：
 * <ul>
 *   <li>双指针：一个从前往后、一个从后往前，相向而行</li>
 *   <li>Character.isLetterOrDigit(char) 判断字符是不是字母或数字</li>
 *   <li>Character.toLowerCase(char) 统一大小写</li>
 *   <li>字符串比较用 equals，不要用 ==</li>
 * </ul>
 *
 * <p>思路一（好想）：先用 StringBuilder 把字母数字挑出来变成小写，
 * 再用 StringBuilder.reverse() 比一比。
 * <p>思路二（更省）：直接在原字符串上用左右两个下标比，遇到标点就跳过。
 * 两种都写一遍，感受一下差别。
 */
public class Exercise05 {

    public boolean isPalindrome(String text) {
        // TODO: 删掉下面这行，写上你的实现
        throw new UnsupportedOperationException("TODO: 实现 isPalindrome 方法");
    }
}
