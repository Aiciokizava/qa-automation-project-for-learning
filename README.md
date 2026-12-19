# QA Automation Project (Web + Mobile)

Учебный и портфолио-проект по автоматизации UI-тестирования на **Java + TestNG**:
- **Web-автотесты (Selenium 4 + WebDriverManager):** проверка портала Wikipedia (https://www.wikipedia.org) — **5 сценариев** (6 тест-кейсов с `@DataProvider`).
- **Mobile-автотесты (Appium Java Client 9 + UiAutomator2):** проверка Android-приложения **Wikipedia (`org.wikipedia`, v50622)** — **4 сценария** на реальном устройстве.

## Результаты прогона

| Набор тестов | Команда | Результат | Время |
| :--- | :--- | :--- | :--- |
| Web UI (Chrome) | `mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml` | **6 / 6 PASS** (`BUILD SUCCESS`) | 12.7 s |
| Mobile UI (Android 12, Huawei MNA-LX9) | `mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml` | **4 / 4 PASS** (`BUILD SUCCESS`) | 99.2 s |

## Стек технологий

- **Java:** JDK 11+ (проверено на Oracle JDK 20.0.2)
- **Сборка:** Apache Maven 3.9.9
- **Web:** Selenium WebDriver 4.27.0, WebDriverManager 5.9.2
- **Mobile:** Appium Java Client 9.3.0, Appium Server v4.1.0, UiAutomator2 v10.8.8
- **Тестовый фреймворк:** TestNG 7.10.2, SLF4J Simple 2.0.16
- **CI:** GitHub Actions (`.github/workflows/web-tests.yml`)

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

### Web UI (`WikipediaWebTest`)
1. `shouldOpenPortalAndDisplayCoreElements` — проверка логотипа, строки поиска и >= 10 языковых разделов на `wikipedia.org`.
2. `shouldNavigateToRussianWikipedia` — переход в русскоязычный раздел (`ru.wikipedia.org`, `lang="ru"`).
3. `shouldSearchArticlesWithDataProvider` — параметризованный поиск (`Selenium (software)`, `Apache Maven`) с проверкой заголовка статьи.
4. `shouldSwitchSearchLanguageOnPortal` — переключение языка поиска на `ru`, поиск «Россия» и проверка URL, языка и заголовка.
5. `shouldHandleNonExistentSearchQuery` — проверка обработки несуществующего запроса и сообщения об отсутствии результатов.

### Mobile UI (`WikipediaMobileTest`)
1. `shouldDisplayMainScreenAndSearchEntry` — пропуск онбординга и проверка нижней навигации (`nav_tab_home` / `nav_tab_search`).
2. `shouldSearchArticleAndVerifyTitle` — поиск «Java», открытие статьи и проверка загрузки и видимого заголовка.
3. `shouldScrollArticleToContentElement` — открытие статьи «Selenium», W3C-свайп и проверка наличия раздела (`Ссылки` / `Примечания` / `References` и др.).
4. `shouldSwitchSearchLanguageAndVerifyLocalizedResult` — переключение вкладки языка на `EN`, поиск «London» и проверка локализованной выдачи.

## Особенности реализации

- **Page Object Model (POM)** с явными ожиданиями (`WebDriverWait`), без жёстких пауз `Thread.sleep`.
- **Web:** выбор языка в скрытом `<select id="searchLanguage">` через `presenceOfElementLocated` + JS fallback для кроссбраузерной стабильности.
- **Mobile (Wikipedia 50622):**
  - навигация к поиску через новую вкладку `nav_tab_search` и карточку `search_card`;
  - работа с результатами поиска на **Jetpack Compose** внутри `fragment_search_results`;
  - единая Appium-сессия на класс (`@BeforeClass` / `@AfterClass`) и `skipServerInstallation=true` для стабильной работы на реальных устройствах Huawei/EMUI без повторных запросов установки служебных APK.

## Инструкция по запуску

### 1. Веб-тесты (Selenium)
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml
```
В headless-режиме (для CI):
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml -Dbrowser=chrome -Dheadless=true
```

### 2. Мобильные тесты (Appium)
1. Проверьте, что устройство доступно: `adb devices`
2. Запустите Appium Server в отдельном терминале: `appium --address 127.0.0.1 --port 4723`
3. Запустите тесты:
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml -Dandroid.udid=<DEVICE_ID> -Dappium.server.url=http://127.0.0.1:4723
```

## Отчёты

После запуска Maven формирует отчёты TestNG / Surefire в каталоге `target/surefire-reports/`.