# Яндекс.Диск REST API — Автотесты

Проект автотестов для [REST API Яндекс.Диска](https://yandex.ru/dev/disk/poligon/).
Покрывает основные методы для операций с файлами, папками,
корзиной, публичными ресурсами и проверки авторизации.
26 тестов сгруппированных по доменам API. Ответы валидируются через типизированные DTO.

---

## 1. Клонирование и запуск

### 1.1 Клонировать проект

```bash
git clone https://github.com/alex-tyz/Y-aqa.git
cd Y-aqa
```

> ⚠️ **Важно:** держите проект в пути **без кириллицы и пробелов**
> (например `C:\projects\ydisk-tests`). Java-агент Allure `aspectjweaver`
> не работает с путями вроде `C:\Users\...\Рабочий стол\тестовое` - тесты упадут
> с `ClassNotFoundException`.

### 1.2 Получить OAuth-токен

Авторизуйтесь на [полигоне Яндекс.Диска](https://yandex.ru/dev/disk/poligon/) — токен
будет в правом верхнем углу.



### 1.3 Создать файл `.env`

```bash
cp .env.example .env
```

Вписать токен:

```
YANDEX_TOKEN=ваш_oauth_токен
```

> Файл `.env` в `.gitignore` - секрет не попадёт в репозиторий.
> Токен также читается из переменной окружения `YANDEX_TOKEN` (удобно для CI).

### 1.4 Запустить

```bash
./gradlew clean test         
./gradlew allureServe         
```

---



## 2. Конфигурация и токен

Доступ к API настраивается через файл `.env` в корне проекта.

- `YANDEX_TOKEN` : OAuth-токен тестового аккаунта Яндекс.Диска.
- Токен читается классом `Config` через библиотеку `dotenv-java`.
- Приоритет источников: сначала `.env`, затем переменная окружения `YANDEX_TOKEN`
  (один код работает и локально, и в CI).

```java
public final class Config {
    public static final String BASE_URL = "https://cloud-api.yandex.net/v1/disk";
    public static final String TOKEN    = resolve("YANDEX_TOKEN");  
}
```


## 3. Группировка и запуск тестов

Тесты помечены тегами `@Tag` (константы в `ru.yandex.disk.tags.Tags`), что позволяет
запускать выборочно.

| Тег | Что покрывает |
|-----|---------------|
| `smoke` | базовая работоспособность ключевых операций |
| `regression` | полный набор функциональных проверок |
| `e2e` | сквозной сценарий жизненного цикла папки |
| `negative` | проверки ошибочных сценариев (4xx) |

```bash
./gradlew test             # все тесты
./gradlew smokeTest        # только smoke
./gradlew regressionTest   # smoke + regression (без e2e)
./gradlew e2eTest          # только e2e
```

#### Пример пометки теста:

```java
@Test
@Tag(Tags.SMOKE) @Tag(Tags.NEGATIVE)
@DisplayName("Запрос с невалидным токеном → 401")
void invalidToken() { ... }
```

---

## 4. Что покрыто

| Метод | Домен | Тесты |
|-------|-------|-------|
| GET | Диск | информация о диске + проверка полей через DTO |
| GET | Файлы | метаинфо ресурса, листинг файлов, last-uploaded |
| GET | Прочее | upload-ссылка, download (404), публичные, корзина, операции |
| POST | Файлы | копирование, перемещение (+ негативные 404/409) |
| PUT | Файлы | создание папки, publish/unpublish, восстановление из корзины |
| PATCH | Файлы | обновление метаданных (запрос и ответ через DTO) |
| DELETE | Файлы | удаление ресурса, очистка корзины |

Проверяются **позитивные** (200/201/204) и **негативные** (401/404/409) сценарии.
Отдельный **E2E-сценарий** проходит полный жизненный цикл папки:
создание → метаданные → копия → перемещение → публикация → корзина → восстановление → удаление.

---

## 5. Структура проекта

```
src/
├── main/java/ru/yandex/disk/
│   ├── client/        # HTTP-клиенты по доменам (Facade)
│   ├── config/        # Config — токен и BASE_URL из .env
│   ├── constants/     # Endpoints, ApiErrors — константы
│   ├── spec/          # Specifications — единая спека запроса (Builder)
│   ├── factory/       # TestDataFactory — тестовые данные
│   └── model/         # DTO для запросов/ответов (Jackson + Lombok)
└── test/java/ru/yandex/disk/
    └── tests/         # тесты по доменам: auth, disk, resources,
                       #   trash, public_resources, operations, e2e
```

---

## 6. Стек

| Технология | Назначение             |
|------------|------------------------|
| Java 11 | язык                   |
| Gradle | сборка и запуск        |
| JUnit 5 | тест-движок            |
| REST Assured | HTTP-клиент для API    |
| Jackson | JSON to DTO             |
| Lombok | геттеры/сеттеры в DTO  |
| AssertJ | fluent-ассерты         |
| Allure | отчёты с шагами и HTTP |
| dotenv-java | токен из `.env`        |

---


## 7. Требования к окружению

- JDK 11 или новее
- OAuth-токен **тестового** аккаунта Яндекс.Диска
- Доступ в интернет (тесты идут по боевому API)
