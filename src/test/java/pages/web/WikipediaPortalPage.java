package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class WikipediaPortalPage extends BaseWebPage {
    private static final By LOGO_TEXT = By.cssSelector("span.central-textlogo__image");
    private static final By SEARCH_INPUT = By.id("searchInput");
    private static final By SEARCH_LANGUAGE_SELECT = By.id("searchLanguage");
    private static final By SEARCH_BUTTON = By.cssSelector("button[type='submit']");
    private static final By RUSSIAN_LINK = By.id("js-link-box-ru");
    private static final By ENGLISH_LINK = By.id("js-link-box-en");
    private static final By LANGUAGE_LINKS = By.cssSelector("div.central-featured-lang");

    public WikipediaPortalPage(WebDriver driver) {
        super(driver);
    }

    public WikipediaPortalPage open(String baseUrl) {
        driver.get(baseUrl);
        waitVisible(SEARCH_INPUT);
        return this;
    }

    public boolean isLogoVisible() {
        return waitVisible(LOGO_TEXT).isDisplayed();
    }

    public boolean isSearchInputVisible() {
        return waitVisible(SEARCH_INPUT).isDisplayed();
    }

    public int getFeaturedLanguagesCount() {
        waitVisible(LANGUAGE_LINKS);
        return driver.findElements(LANGUAGE_LINKS).size();
    }

    public WikipediaPortalPage selectSearchLanguage(String languageCode) {
        WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(SEARCH_LANGUAGE_SELECT));
        try {
            new Select(selectElement).selectByValue(languageCode);
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change', {bubbles: true}));",
                    selectElement, languageCode);
        }
        return this;
    }

    public WikipediaArticlePage search(String query) {
        type(SEARCH_INPUT, query);
        click(SEARCH_BUTTON);
        return new WikipediaArticlePage(driver);
    }

    public WikipediaArticlePage openRussianWiki() {
        click(RUSSIAN_LINK);
        return new WikipediaArticlePage(driver);
    }

    public WikipediaArticlePage openEnglishWiki() {
        click(ENGLISH_LINK);
        return new WikipediaArticlePage(driver);
    }
}