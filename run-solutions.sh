#!/usr/bin/env bash
#
# 用参考答案跑一遍全部测试。
#
# 两个用途：
#   1. 确认测试本身是好的（应该全部通过）
#   2. 卡了很久之后，对照答案看看别人怎么写
#
#   ./run-solutions.sh           全部
#   ./run-solutions.sh unit2     只看 Unit 2 的答案跑出来是什么样

set -euo pipefail

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

SOURCE_ROOT=solutions exec "$PROJECT_DIR/run-tests.sh" "$@"
