package unit5;

import java.util.Objects;

/**
 * Unit 5 · 第 5 题：泛型工具类 Pair
 *
 * <p>题目：补全 Pair 这个可以装两个任意类型对象的类。名字里的 A、B 是类型参数，用的时候再指定具体类型。
 *
 * <p>要求：
 * <ul>
 *   <li>构造器存下 first 和 second</li>
 *   <li>swap() 返回一个新的 Pair，但是两个值对调，类型也跟着变成 Pair&lt;B, A&gt;</li>
 *   <li>equals：两个 Pair 的两个值都相等才算相等（记得先用 instanceof 判断类型）</li>
 *   <li>hashCode：和 equals 配套，用 Objects.hash(first, second) 最省事</li>
 *   <li>toString：返回 (1, two) 这种格式，括号 + 逗号 + 空格</li>
 * </ul>
 *
 * <p>考察点：
 * <ul>
 *   <li>泛型类：class Pair&lt;A, B&gt;，字段和方法都能用 A、B 当类型</li>
 *   <li>equals 的约定：自己等于自己、两个相等的对象 hashCode 必须相同</li>
 *   <li>equals 的参数必须是 Object，写错了就变成重载而不是重写（加上 @Override 就能发现）</li>
 * </ul>
 *
 * <p>这是个很实用的类，很多 Java 项目里都有类似的实现。
 */
public class Exercise05 {

    public static final class Pair<A, B> {

        private final A first;
        private final B second;

        public Pair(A first, B second) {
            // TODO: 给两个字段赋值
            throw new UnsupportedOperationException("TODO: 实现 Pair 构造器");
        }

        public A getFirst() {
            // TODO: 实现
            throw new UnsupportedOperationException("TODO: 实现 getFirst 方法");
        }

        public B getSecond() {
            // TODO: 实现
            throw new UnsupportedOperationException("TODO: 实现 getSecond 方法");
        }

        public Pair<B, A> swap() {
            // TODO: 返回一个 new Pair<>(second, first)
            throw new UnsupportedOperationException("TODO: 实现 swap 方法");
        }

        @Override
        public boolean equals(Object other) {
            // TODO: 实现
            throw new UnsupportedOperationException("TODO: 实现 equals 方法");
        }

        @Override
        public int hashCode() {
            // TODO: 实现（用 Objects.hash）
            throw new UnsupportedOperationException("TODO: 实现 hashCode 方法");
        }

        @Override
        public String toString() {
            // TODO: 返回 "(" + first + ", " + second + ")"
            throw new UnsupportedOperationException("TODO: 实现 toString 方法");
        }
    }
}
