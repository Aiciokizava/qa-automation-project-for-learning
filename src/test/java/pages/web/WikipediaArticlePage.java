package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WikipediaArticlePage extends BaseWebPage {
    private static final By FIRST_HEADING = By.id("firstHeading");
    private static final By ARTICLE_BODY = By.id("mw-content-text");
    private static final By HTML_ROOT = By.tagName("html");
    private static final By NO_RESULTS_MESSAGE = By.cssSelector(".mw-search-nonefound");

    public WikipediaArticlePage(WebDriver driver) {
        super(driver);
    }

    public WikipediaArticlePage waitUntilLoaded() {
        waitVisible(FIRST_HEADING);
        return this;
    }

    public WikipediaArticlePage waitUntilUrlContains(String part) {
        wait.until(ExpectedConditions.urlContains(part));
        return this;
    }

    public String getHeadingText() {
        return waitVisible(FIRST_HEADING).getText().trim();
    }

    public String getPageLanguage() {
        return waitVisible(HTML_ROOT).getAttribute("lang");
    }

    public boolean isArticleBodyVisible() {
        return waitVisible(ARTICLE_BODY).isDisplayed();
    }

    public boolean hasNoSearchResultsMessage() {
        return waitVisible(NO_RESULTS_MESSAGE).isDisplayed();
    }

    public boolean isSearchResultsPageDisplayed() {
        return wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(NO_RESULTS_MESSAGE),
                ExpectedConditions.urlContains("search=")
        ));
    }
}