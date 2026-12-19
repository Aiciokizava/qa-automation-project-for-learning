package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchPage extends BaseMobilePage {
    private static final By SEARCH_INPUT = AppiumBy.id("org.wikipedia:id/search_src_text");
    private static final By MORE_LANGUAGES_BUTTON = AppiumBy.id("org.wikipedia:id/more_languages");
    // В Wikipedia 50622 список результатов выполнен на Compose без resource-id у строк
    private static final By RESULT_TEXT_VIEWS = AppiumBy.xpath(
            "//*[@resource-id='org.wikipedia:id/fragment_search_results']//android.widget.TextView[string-length(@text)>0]");

    public SearchPage(AndroidDriver driver) {
        super(driver);
    }

    public SearchPage enterQuery(String query) {
        WebElement input = waitClickable(SEARCH_INPUT);
        input.click();
        input.clear();
        input.sendKeys(query);
        // Подтверждаем ввод, если выдача не появилась сразу
        if (!isDisplayed(RESULT_TEXT_VIEWS, 3)) {
            driver.pressKey(new KeyEvent(AndroidKey.ENTER));
        }
        return this;
    }

    public List<WebElement> getResultTextElements() {
        waitVisible(RESULT_TEXT_VIEWS);
        return driver.findElements(RESULT_TEXT_VIEWS);
    }

    public int waitForResultsCount() {
        return getResultTextElements().size();
    }

    public String getFirstResultTitle() {
        return getResultTextElements().get(0).getText().trim();
    }

    public ArticlePage openFirstResult() {
        getResultTextElements().get(0).click();
        return new ArticlePage(driver);
    }

    public ArticlePage openResultContaining(String expectedSubstring) {
        String lowerExpected = expectedSubstring.toLowerCase();
        for (WebElement element : getResultTextElements()) {
            String text = element.getText().trim();
            if (text.toLowerCase().contains(lowerExpected)) {
                element.click();
                return new ArticlePage(driver);
            }
        }
        return openFirstResult();
    }

    public SearchPage selectLanguageCode(String code) {
        By langCode = AppiumBy.androidUIAutomator(
                "new UiSelector().resourceId(\"org.wikipedia:id/langCodeText\").text(\"" + code.toUpperCase() + "\")");
        if (isDisplayed(langCode, 4)) {
            click(langCode);
        }
        return this;
    }

    public LanguageSettingsPage openLanguagePicker() {
        click(MORE_LANGUAGES_BUTTON);
        return new LanguageSettingsPage(driver);
    }
}