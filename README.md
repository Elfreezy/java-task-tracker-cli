# Task Tracker CLI

Приложение для отслеживания задач. Взаимодействие через командную строку. Возможно редактировать, добавлять, изменять задачи.

## Features
- Добавление, удаление и редактирование задач
- Измениние статуса задач
- Вывод общего списка задач
- Вывод списка закач по статусу

## Пример использования

```
# Добавиление новой задачи
java Main add "Buy groceries"

# Обновление и удаление задачи
java Main update 1 "Buy groceries and cook dinner"
java Main delete 1

# Изменение статуса задачи
java Main mark-in-progress 1
java Main mark-done 1

# Вывод всех задач
java Main list

# Вывод задач с заданным статусом
java Main list done
java Main list todo
java Main list in-progress
```
