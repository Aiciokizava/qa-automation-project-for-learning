package tests.web;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.WikipediaArticlePage;
import pages.web.WikipediaPortalPage;

public class WikipediaWebTest extends BaseWebTest {

    @DataProvider(name = "englishSearchQueries")
    public Object[][] englishSearchQueries() {
        return new Object[][]{
                {"Selenium (software)", "Selenium (software)"},
                {"Apache Maven", "Apache Maven"}
        };
    }

    @Test(priority = 1, description = "Проверка отображения основных элементов главной страницы wikipedia.org")
    public void shouldOpenPortalAndDisplayCoreElements() {
        WikipediaPortalPage portal = new WikipediaPortalPage(driver).open(baseUrl);

        Assert.assertTrue(portal.isLogoVisible(), "Логотип Wikipedia должен отображаться");
        Assert.assertTrue(portal.isSearchInputVisible(), "Строка поиска должна отображаться");
        Assert.assertTrue(portal.getFeaturedLanguagesCount() >= 10,
                "На главной странице должно отображаться не менее 10 языковых разделов");
    }

    @Test(priority = 2, description = "Навигация в русскоязычный раздел Wikipedia")
    public void shouldNavigateToRussianWikipedia() {
        WikipediaPortalPage portal = new WikipediaPortalPage(driver).open(baseUrl);
        WikipediaArticlePage russianMain = portal.openRussianWiki()
                .waitUntilUrlContains("ru.wikipedia.org");

        Assert.assertTrue(russianMain.getCurrentUrl().contains("ru.wikipedia.org"),
                "URL должен вести на ru.wikipedia.org");
        Assert.assertEquals(russianMain.getPageLanguage(), "ru",
                "Язык страницы должен быть 'ru'");
        Assert.assertTrue(russianMain.isArticleBodyVisible(),
                "Контент главной страницы русского раздела должен отображаться");
    }

    @Test(priority = 3, dataProvider = "englishSearchQueries",
            description = "Параметризованный поиск статей с проверкой заголовка")
    public void shouldSearchArticlesWithDataProvider(String query, String expectedHeading) {
        WikipediaPortalPage portal = new WikipediaPortalPage(driver).open(baseUrl);
        portal.selectSearchLanguage("en");
        WikipediaArticlePage article = portal.search(query).waitUntilLoaded();

        Assert.assertTrue(article.isArticleBodyVisible(), "Тело статьи должно отображаться");
        Assert.assertEquals(article.getHeadingText(), expectedHeading,
                "Заголовок открытой статьи должен совпадать с ожидаемым");
    }

    @Test(priority = 4, description = "Переключение языка поиска на русский и открытие статьи")
    public void shouldSwitchSearchLanguageOnPortal() {
        WikipediaPortalPage portal = new WikipediaPortalPage(driver).open(baseUrl);
        portal.selectSearchLanguage("ru");
        WikipediaArticlePage article = portal.search("Россия")
                .waitUntilLoaded()
                .waitUntilUrlContains("ru.wikipedia.org");

        Assert.assertTrue(article.getCurrentUrl().contains("ru.wikipedia.org"),
                "После выбора языка 'ru' поиск должен открывать ru.wikipedia.org");
        Assert.assertEquals(article.getPageLanguage(), "ru",
                "Атрибут lang статьи должен быть 'ru'");
        Assert.assertEquals(article.getHeadingText(), "Россия",
                "Заголовок статьи должен быть 'Россия'");
    }

    @Test(priority = 5, description = "Проверка корректной обработки несуществующего поискового запроса")
    public void shouldHandleNonExistentSearchQuery() {
        String unknownQuery = "zzqqxxvv99887766nonexistent";
        WikipediaPortalPage portal = new WikipediaPortalPage(driver).open(baseUrl);
        portal.selectSearchLanguage("en");
        WikipediaArticlePage searchPage = portal.search(unknownQuery);

        Assert.assertTrue(searchPage.isSearchResultsPageDisplayed(),
                "Должна открыться страница результатов поиска");
        Assert.assertTrue(searchPage.hasNoSearchResultsMessage(),
                "Для несуществующего запроса должно отображаться сообщение об отсутствии результатов");
    }
}