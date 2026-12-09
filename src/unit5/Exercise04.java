package unit5;

/**
 * Unit 5 · 第 4 题：解析正整数
 *
 * <p>题目：实现 parsePositiveInt，把字符串转成正整数。允许首尾有空白，例如 " 42 " 得到 42。
 *
 * <p>以下情况都抛 IllegalArgumentException：字符串是 null；不是数字；小于等于 0；数字太大超出 int 范围。
 *
 * <p>考察点：
 * <ul>
 *   <li>Integer.parseInt() 遇到非法输入会抛 NumberFormatException</li>
 *   <li>try / catch：抓住底层异常，换成一个对调用方更友好的异常，并保留原因（cause）</li>
 *   <li>抛异常时带上原因：throw new IllegalArgumentException("...", e)</li>
 * </ul>
 *
 * <p>为什么要包装异常？因为调用方关心的是"这个输入不合法"，而不是"底层哪个方法报错了"。
 */
public class Exercise04 {

    public int parsePositiveInt(String text) {
        // TODO: 实现
        throw new UnsupportedOperationException("TODO: 实现 parsePositiveInt 方法");
    }
}
