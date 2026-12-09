package unit4;

import java.util.ArrayList;
import java.util.List;

/**
 * Unit 4 · 第 3 题：学生成绩
 *
 * <p>题目：一个学生可以不断添加成绩，需要能算出平均分和最高分。
 *
 * <p>要求：
 * <ul>
 *   <li>addScore：分数必须在 0 到 100 之间（含），否则抛 IllegalArgumentException</li>
 *   <li>average：没有成绩时返回 0，否则返回平均分（double）</li>
 *   <li>highest：没有成绩时返回 0，否则返回最高分</li>
 *   <li>scoreCount：返回已有成绩条数</li>
 * </ul>
 *
 * <p>考察点：
 * <ul>
 *   <li>字段是集合时怎么初始化：private final List&lt;Integer&gt; scores = new ArrayList&lt;&gt;();</li>
 *   <li>final 修饰的引用字段：引用不能换，但集合里的内容可以继续加</li>
 *   <li>int 除法的坑：整数相加再除以个数会丢小数，要写成 (double) sum / scores.size()</li>
 *   <li>空集合的处理，避免除以 0</li>
 * </ul>
 */
public class Exercise03 {

    private final String name;
    private final List<Integer> scores = new ArrayList<>();

    public Exercise03(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addScore(int score) {
        // TODO: 校验范围后加进 scores
        throw new UnsupportedOperationException("TODO: 实现 addScore 方法");
    }

    public double average() {
        // TODO: 实现（注意空集合和 int 除法）
        throw new UnsupportedOperationException("TODO: 实现 average 方法");
    }

    public int highest() {
        // TODO: 实现
        throw new UnsupportedOperationException("TODO: 实现 highest 方法");
    }

    public int scoreCount() {
        // TODO: 实现
        throw new UnsupportedOperationException("TODO: 实现 scoreCount 方法");
    }
}
