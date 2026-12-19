package tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.ArticlePage;
import pages.mobile.SearchPage;

public class WikipediaMobileTest extends BaseMobileTest {

    @Test(priority = 1, description = "Проверка отображения главного экрана Wikipedia и кнопки перехода к поиску")
    public void shouldDisplayMainScreenAndSearchEntry() {
        Assert.assertTrue(mainFeedPage.isMainNavigationVisible(),
                "Нижняя панель навигации (Главная / Поиск) должна отображаться");
        Assert.assertTrue(mainFeedPage.isSearchEntryVisible(),
                "Точка входа в поиск должна отображаться на главном экране");
    }

    @Test(priority = 2, description = "Поиск статьи по ключевому слову и проверка заголовка открытой статьи")
    public void shouldSearchArticleAndVerifyTitle() {
        SearchPage searchPage = mainFeedPage.openSearch();
        searchPage.enterQuery("Java");

        Assert.assertTrue(searchPage.waitForResultsCount() > 0,
                "Поиск должен вернуть хотя бы один результат");

        ArticlePage articlePage = searchPage.openResultContaining("Java");
        Assert.assertTrue(articlePage.isArticleLoaded(),
                "Страница статьи должна успешно загрузиться");
        Assert.assertTrue(articlePage.hasVisibleText("Java"),
                "Открытая статья должна содержать заголовок/текст 'Java'");
    }

    @Test(priority = 3, description = "Прокрутка статьи вниз до определённого раздела и проверка его наличия")
    public void shouldScrollArticleToContentElement() {
        SearchPage searchPage = mainFeedPage.openSearch();
        searchPage.enterQuery("Selenium");

        ArticlePage articlePage = searchPage.openResultContaining("Selenium");
        Assert.assertTrue(articlePage.isArticleLoaded(),
                "Страница статьи должна успешно загрузиться");

        boolean found = articlePage.scrollToAnyText(
                "Ссылки", "Примечания", "Литература", "См. также", "References", "See also", "History", "История"
        );
        Assert.assertTrue(found, "После прокрутки в статье должен отображаться один из разделов");
    }

    @Test(priority = 4, description = "Переключение языка поиска на английский (EN) и проверка результатов")
    public void shouldSwitchSearchLanguageAndVerifyLocalizedResult() {
        SearchPage searchPage = mainFeedPage.openSearch();
        searchPage.selectLanguageCode("EN");
        searchPage.enterQuery("London");

        Assert.assertTrue(searchPage.waitForResultsCount() > 0,
                "Поиск на английском языке должен вернуть результаты");
        String firstResult = searchPage.getFirstResultTitle();
        Assert.assertTrue(firstResult.toLowerCase().contains("london"),
                "Первый результат поиска должен содержать 'London', получено: " + firstResult);
    }
}