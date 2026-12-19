package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LanguageSettingsPage extends BaseMobilePage {
    private static final By ADD_LANGUAGE_BUTTON = AppiumBy.id("org.wikipedia:id/add_language_button");
    private static final By MENU_SEARCH_LANGUAGE = AppiumBy.id("org.wikipedia:id/menu_search_language");
    private static final By SEARCH_LANGUAGE_INPUT = AppiumBy.id("org.wikipedia:id/search_src_text");
    private static final By LANGUAGE_SUBTITLE = AppiumBy.id("org.wikipedia:id/localized_language_name");
    private static final By NAVIGATE_UP = AppiumBy.androidUIAutomator(
            "new UiSelector().descriptionMatches(\"(?i)navigate up|перейти вверх|назад|back\")");
    private static final By WIKIPEDIA_LANGUAGES_ITEM = AppiumBy.androidUIAutomator(
            "new UiSelector().textMatches(\"(?i).*wikipedia languages.*|.*языки википедии.*\")");

    public LanguageSettingsPage(AndroidDriver driver) {
        super(driver);
    }

    public LanguageSettingsPage openWikipediaLanguagesIfOnSettings() {
        if (isDisplayed(WIKIPEDIA_LANGUAGES_ITEM, 2)) {
            click(WIKIPEDIA_LANGUAGES_ITEM);
        }
        return this;
    }

    public void addLanguage(String languageQuery) {
        openWikipediaLanguagesIfOnSettings();
        By existingLang = AppiumBy.androidUIAutomator(
                "new UiSelector().textContains(\"" + languageQuery + "\")");
        if (!isDisplayed(existingLang, 2)) {
            if (isDisplayed(ADD_LANGUAGE_BUTTON, 4)) {
                click(ADD_LANGUAGE_BUTTON);
            }
            if (isDisplayed(MENU_SEARCH_LANGUAGE, 4)) {
                click(MENU_SEARCH_LANGUAGE);
            }
            if (isDisplayed(SEARCH_LANGUAGE_INPUT, 4)) {
                waitVisible(SEARCH_LANGUAGE_INPUT).sendKeys(languageQuery);
            }
            if (isDisplayed(LANGUAGE_SUBTITLE, 5)) {
                click(LANGUAGE_SUBTITLE);
            } else {
                clickIfPresent(existingLang, 3);
            }
        }
        clickIfPresent(NAVIGATE_UP, 3);
    }
}