#!/bin/sh

# ==========================================
# Скрипт: run_detekt.sh
#
# Задача: проверить проект на соответствие правилам detekt
# Что делает:
# 1. Запускает проверку detekt в корне проекта
# 2. Если detekt находит ошибки (exit code != 0), открывает HTML-отчёты, где есть нарушения
#    (где Total не равен 0)
# ==========================================

cd "$(git rev-parse --show-toplevel)"

./gradlew detekt --no-daemon
RESULT=$?

if [ $RESULT -ne 0 ]; then
  find . -type f -path "*/build/reports/detekt/detekt.html" ! -path "*/detekt_rules/*" | while read REPORT; do
    if ! grep -q 'Total: 0' "$REPORT"; then
      open "$REPORT"
    fi
  done
fi

if [ $RESULT -ne 0 ]; then
    printf "\033[31m ❌  Detekt check failed.\033[0m\n"
    exit 1
else
    printf "\033[32m ✅  Detekt check passed.\033[0m\n"
fi

exit 0
