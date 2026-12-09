package unit5;

import java.util.HashMap;
import java.util.Map;

/**
 * Unit 5 · 第 2 题：统计词频
 *
 * <p>题目：实现 wordCount，统计一句话里每个单词出现了几次。统一转成小写，按空白字符拆分，忽略空串。
 *
 * <p>传入 null 时抛 IllegalArgumentException；传入空串或全是空白的字符串，返回空 Map。
 *
 * <p>例："the cat the" 得到 {the=2, cat=1}
 *
 * <p>考察点：
 * <ul>
 *   <li>Map 的用法：get / put / getOrDefault / merge</li>
 *   <li>键不存在时怎么处理：get 返回 null 说明第一次遇到这个词</li>
 *   <li>String.split("\\s+") 按任意空白拆分，配合 trim() 去掉首尾空白</li>
 * </ul>
 *
 * <p>两种写法都值得写一遍：counts.put(word, counts.getOrDefault(word, 0) + 1); 和 counts.merge(word, 1, Integer::sum);
 */
public class Exercise02 {

    public Map<String, Integer> wordCount(String text) {
        // TODO: 实现
        throw new UnsupportedOperationException("TODO: 实现 wordCount 方法");
    }
}
