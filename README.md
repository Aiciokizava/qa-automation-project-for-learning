# QA Automation Project (Web + Mobile)

Учебный и портфолио-проект по автоматизации UI-тестирования на **Java + TestNG**:
- **Web-автотесты (Selenium 4 + WebDriverManager):** проверка портала Wikipedia (https://www.wikipedia.org) — **5 сценариев** (6 тест-кейсов с `@DataProvider`).
- **Mobile-автотесты (Appium Java Client 9 + UiAutomator2):** проверка Android-приложения **Wikipedia (`org.wikipedia`, v50622)** — **4 сценария** на реальном устройстве.

## Проверенное окружение и результаты прогона

- **ОС:** Windows 11
- **JDK:** Oracle JDK 20.0.2 (совместимо с JDK 11+)
- **Сборка:** Apache Maven 3.9.9
- **Браузер:** Google Chrome 159 (драйвер загружается автоматически через WebDriverManager)
- **Мобильное устройство:** Huawei MNA-LX9, Android 12, Wikipedia APK v50622 (официальный релиз из F-Droid `org.wikipedia`)
- **Appium:** Appium Server v4.1.0, драйвер `uiautomator2` v10.8.8

| Набор тестов | Команда | Результат | Время |
| :--- | :--- | :--- | :--- |
| Web UI (Chrome) | `mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml` | **6 / 6 PASS** (`BUILD SUCCESS`) | 12.7 s |
| Mobile UI (Android 12, Huawei MNA-LX9) | `mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml` | **4 / 4 PASS** (`BUILD SUCCESS`) | 99.2 s |

## Стек технологий и зависимости (`pom.xml`)

- Selenium WebDriver `4.27.0`
- WebDriverManager `5.9.2`
- Appium Java Client `9.3.0`
- TestNG `7.10.2`
- SLF4J Simple `2.0.16`
- GitHub Actions CI (`.github/workflows/web-tests.yml`)

## Структура проекта

```text
qa-automation-project/
├── .github/workflows/web-tests.yml
├── pom.xml
├── README.md
└── src/test/
    ├── resources/
    │   ├── config.properties
    │   ├── testng-web.xml
    │   └── testng-mobile.xml
    └── java/
        ├── config/ConfigReader.java
        ├── utils/
        │   ├── WebDriverFactory.java
        │   └── AppiumDriverFactory.java
        ├── pages/
        │   ├── web/
        │   │   ├── BaseWebPage.java
        │   │   ├── WikipediaPortalPage.java
        │   │   └── WikipediaArticlePage.java
        │   └── mobile/
        │       ├── BaseMobilePage.java
        │       ├── OnboardingPage.java
        │       ├── MainFeedPage.java
        │       ├── SearchPage.java
        │       ├── ArticlePage.java
        │       └── LanguageSettingsPage.java
        └── tests/
            ├── web/
            │   ├── BaseWebTest.java
            │   └── WikipediaWebTest.java
            └── mobile/
                ├── BaseMobileTest.java
                └── WikipediaMobileTest.java
```

## Покрытие тестами

### Часть 1. Web UI (`WikipediaWebTest`)
1. `shouldOpenPortalAndDisplayCoreElements` — проверка логотипа, строки поиска и >= 10 языковых разделов на `wikipedia.org`.
2. `shouldNavigateToRussianWikipedia` — переход в русскоязычный раздел (`ru.wikipedia.org`, `lang="ru"`).
3. `shouldSearchArticlesWithDataProvider` — параметризованный поиск (`Selenium (software)`, `Apache Maven`) с проверкой заголовка статьи.
4. `shouldSwitchSearchLanguageOnPortal` — переключение языка поиска на `ru`, поиск «Россия» и проверка URL, языка и заголовка.
5. `shouldHandleNonExistentSearchQuery` — проверка обработки несуществующего запроса и сообщения об отсутствии результатов.

### Часть 2. Mobile UI (`WikipediaMobileTest`)
1. `shouldDisplayMainScreenAndSearchEntry` — пропуск онбординга и проверка нижней навигации (`nav_tab_home` / `nav_tab_search`).
2. `shouldSearchArticleAndVerifyTitle` — поиск «Java», открытие статьи и проверка загрузки и видимого заголовка.
3. `shouldScrollArticleToContentElement` — открытие статьи «Selenium», W3C-свайп и проверка наличия раздела (`Ссылки` / `Примечания` / `References` и др.).
4. `shouldSwitchSearchLanguageAndVerifyLocalizedResult` — переключение вкладки языка на `EN`, поиск «London» и проверка локализованной выдачи.

## Особенности реализации

- **Page Object Model (POM)** с явными ожиданиями (`WebDriverWait`), без `Thread.sleep` и без неявных ожиданий.
- **Web:** выбор языка в скрытом `<select id="searchLanguage">` через `presenceOfElementLocated` + JS fallback для кроссбраузерной стабильности.
- **Mobile (Wikipedia 50622):**
  - навигация к поиску через новую вкладку `nav_tab_search` и карточку `search_card`;
  - работа с результатами поиска на **Jetpack Compose** внутри `fragment_search_results`;
  - единая Appium-сессия на класс (`@BeforeClass` / `@AfterClass`) для стабильной и быстрой работы.

## Требования к окружению

- JDK 11+ (`JAVA_HOME`)
- Apache Maven 3.9+ (`mvn -version`)
- Google Chrome (или Edge / Firefox) для веб-тестов
- Для мобильных тестов:
  - Node.js + Appium Server: `npm install -g appium && appium driver install uiautomator2`
  - Android SDK Platform-Tools (`adb`) и `ANDROID_HOME`
  - Подключённое Android-устройство (USB-отладка) или эмулятор с установленным APK Wikipedia (`org.wikipedia`)

## Инструкция по запуску

### 1. Веб-тесты (Selenium)
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml
```
В headless-режиме (для CI):
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml -Dbrowser=chrome -Dheadless=true
```
В другом браузере (`firefox` / `edge`):
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml -Dbrowser=edge
```

### 2. Мобильные тесты (Appium)
1. Проверьте подключение устройства или эмулятора:
   ```bash
   adb devices
   ```
2. В отдельном окне терминала запустите Appium Server:
   ```bash
   appium --address 127.0.0.1 --port 4723
   ```
3. Запустите мобильные тесты:
   ```bash
   mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml
   ```

Если подключено несколько устройств, передайте `udid` явно:
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml -Dandroid.udid=<DEVICE_ID> -Dappium.server.url=http://127.0.0.1:4723
```

> **Примечание для Huawei / EMUI:** если после первой установки служебных APK `io.appium.uiautomator2.server` оболочка повторно запрашивает подтверждение установки, передавайте флаги пропуска повторной установки:
> ```bash
> mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml -Dandroid.skipServerInstallation=true -Dandroid.skipDeviceInitialization=true
> ```

*(В PowerShell параметры `-D...` рекомендуется оборачивать в двойные кавычки: `"-DsuiteXmlFile=..."`.)*

## Параметры `src/test/resources/config.properties`

| Параметр | Значение по умолчанию | Назначение |
| :--- | :--- | :--- |
| `web.baseUrl` | `https://www.wikipedia.org` | Базовый URL сайта |
| `browser` | `chrome` | `chrome`, `firefox` или `edge` |
| `headless` | `false` | Запуск браузера без UI |
| `appium.server.url` | `http://127.0.0.1:4723` | Адрес Appium Server |
| `android.appPackage` | `org.wikipedia` | Пакет приложения Wikipedia |
| `android.appActivity` | `org.wikipedia.main.MainActivity` | Стартовая Activity |
| `android.noReset` | `true` | Сохранять состояние приложения между сессиями |
| `android.skipServerInstallation` | `false` | Не переустанавливать UiAutomator2 Server |
| `android.skipDeviceInitialization` | `false` | Пропускать повторную инициализацию устройства |

## Пример отчётов (Surefire / TestNG)

Отчёты автоматически сохраняются в `target/surefire-reports/` (XML и текстовые файлы).

### Web UI (`testng-web.xml`)
```text
[INFO] Running TestSuite
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 12.72 s -- in TestSuite
[INFO] BUILD SUCCESS
```

### Mobile UI (`testng-mobile.xml`)
```text
[INFO] Running TestSuite
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 99.23 s -- in TestSuite
[INFO] BUILD SUCCESS
```