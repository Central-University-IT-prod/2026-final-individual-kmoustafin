#!/bin/sh

# ==========================================
# Скрипт: run_prepush_checks.sh
#
# Задача: проверить проект перед пушем в удаленный репозиторий
# Что делает:
# 1. Проверяет, что отсутствуют незакоммиченные файлы
# 2. Запускает проверку детект через скрипт run_detekt.sh
# ==========================================

UNCOMMITTED=$(git status --porcelain)

if [ -n "$UNCOMMITTED" ]; then
    printf "\033[31m ❌  You have uncommitted changes. Please commit or stash them before pushing.\033[0m\n"
    git status --short
    exit 1
fi

printf "\033[32m ✅  No uncommitted changes.\033[0m\n\n"

sh scripts/run_detekt.sh > /dev/null 2>&1
RESULT=$?

if [ $RESULT -ne 0 ]; then
    printf "\033[31m ❌  Detekt check failed.\033[0m\n"
    exit 1
fi

printf "\033[32m ✅  Detekt check passed.\033[0m\n"
exit 0