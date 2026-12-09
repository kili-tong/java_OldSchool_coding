#!/usr/bin/env bash
#
# 判题脚本：编译代码 + 运行 JUnit 测试。
#
# 常用姿势：
#   ./run-tests.sh                        跑全部 5 个单元
#   ./run-tests.sh unit3                  只跑 Unit 3
#   ./run-tests.sh unit3.Exercise02Test   只跑某一个测试类
#
# 想关掉彩色输出：NO_COLOR=1 ./run-tests.sh
#
# 环境变量 SOURCE_ROOT 默认是 src（你的作业）。
# run-solutions.sh 会把它换成 solutions（参考答案），脚本逻辑完全一样。

set -euo pipefail

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$PROJECT_DIR"

SOURCE_ROOT="${SOURCE_ROOT:-src}"
OUT_DIR="build/classes-${SOURCE_ROOT}"

if ! command -v javac >/dev/null 2>&1; then
    echo "找不到 javac。请先安装 JDK（17 或更高版本），然后重新打开终端。" >&2
    exit 1
fi

mkdir -p build
rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"
find "$SOURCE_ROOT" test -name '*.java' | sort > build/sources-${SOURCE_ROOT}.txt

if ! javac -encoding UTF-8 -d "$OUT_DIR" -cp "lib/*" "@build/sources-${SOURCE_ROOT}.txt"; then
    echo
    echo "编译失败了。上面带 .java 文件名和行号的错误要先修掉，测试才能跑起来。"
    exit 2
fi

java -Dfile.encoding=UTF-8 -cp "$OUT_DIR:lib/*" tools.RunTests "$@"
