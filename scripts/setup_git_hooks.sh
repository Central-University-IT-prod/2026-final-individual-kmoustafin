#!/bin/sh

# ==========================================
# Скрипт: setup_git_hooks.sh
#
# Задача: настроить git hooks в проекте
# Что делает: обновляет конфиг pre-push-hooks в .git
# ==========================================

SCRIPT_TO_RUN="scripts/run_prepush_checks.sh"
PRE_PUSH_HOOK=".git/hooks/pre-push"

cat > "$PRE_PUSH_HOOK" <<'EOL'
#!/bin/sh

printf "\033[33m 🥸   Running pre-push checks...\033[0m\n\n"

sh scripts/run_prepush_checks.sh

exit $?
EOL

chmod +x "$PRE_PUSH_HOOK"

printf "\033[32m ✅  Git pre-push hook successfully installed!\033[0m\n"