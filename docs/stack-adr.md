# Технический стек проекта

- Jetpack Compose UI
- Dagger Hilt DI
- Ktor Network Client
- Room database
- Detekt
- Основная архитектура MVVM
- В качестве архитектуры сложных фичей используется MVI на основе разработанной
  библиотеки [ProdMVI](./prod-mvi.md)
- Для работы с SDUI был выбран [DivKit](https://divkit.tech/)

# Обоснования

## [ADR - DI в проекте](adr/adr-di.md)

## [ADR - Работа с сетью](adr/adr-network.md)

## [ADR - Локальная база данных](adr/adr-database.md)

## [ADR - Архитектура управления состоянием](adr/adr-architecture.md)

## [ADR - Использование MVI в качестве архитектуры сложных экранов](adr/adr-mvi-architecture.md)

## [ADR - Использование api/impl подхода](adr/adr-api-impl.md)

## [ADR - подход к реализации SDUI](adr/adr-sdui.md)