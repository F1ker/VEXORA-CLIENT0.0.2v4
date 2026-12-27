# VEXORA 0.0.2 — PATCH 4 STATUS

## Подтверждённое содержимое
- Fabric client initializer, Module/Setting/Config основы.
- ClickGUI Stage 3 с категориями, поиском, настройками модулей, темами Classic/Glass и существующими контролами.
- Обновлённая геометрическая V-эмблема и её использование в заголовке ClickGUI.
- GitHub Actions workflow для запуска тестов и Gradle build.

## Не завершено
- HUD Editor с drag-and-drop при открытом Minecraft chat.
- Независимые HUD-компоненты и сохранение их координат.
- Watermark presets.
- Target HUD.
- Ambiance / Sky Editor / Fog Editor.
- Переключение RU/EN непосредственно из интерфейса.
- Полный компактный редизайн ClickGUI и квадратный селектор шести тем.
- FullBright без эффекта Night Vision.

## Проверки
- Java 21 доступна в окружении.
- Локальный Gradle не установлен, поэтому Gradle build против Minecraft 1.21.11 здесь не запускался.
- `java tools/RunTests.java` — вспомогательные тесты ядра; они не подтверждают runtime-совместимость Minecraft UI.
- GitHub Actions должен быть запущен в репозитории пользователя для фактической проверки сборки JAR.

## Исходная база
Архив Stage 3, доступный в этой переписке. Изменения, внесённые пользователем позднее в GitHub, автоматически не импортированы.
