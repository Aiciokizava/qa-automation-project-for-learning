package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class MainFeedPage extends BaseMobilePage {
    private static final By NAV_TAB_HOME = AppiumBy.id("org.wikipedia:id/nav_tab_home");
    private static final By NAV_TAB_SEARCH = AppiumBy.id("org.wikipedia:id/nav_tab_search");
    private static final By NAV_TAB_MORE = AppiumBy.id("org.wikipedia:id/nav_tab_more");
    private static final By SEARCH_CARD = AppiumBy.id("org.wikipedia:id/search_card");
    private static final By SEARCH_CONTAINER_LEGACY = AppiumBy.id("org.wikipedia:id/search_container");
    private static final By SETTINGS_MENU = AppiumBy.id("org.wikipedia:id/main_drawer_settings_container");
    private static final By GOT_IT_POPUP = AppiumBy.androidUIAutomator(
            "new UiSelector().textMatches(\"(?i)got it|понятно|close|закрыть|нет, спасибо|no thanks\")");

    public MainFeedPage(AndroidDriver driver) {
        super(driver);
    }

    public void dismissOptionalDialogs() {
        clickIfPresent(GOT_IT_POPUP, 1);
    }

    public boolean isMainNavigationVisible() {
        return isDisplayed(NAV_TAB_HOME, 8) && isDisplayed(NAV_TAB_SEARCH, 5);
    }

    public boolean isSearchEntryVisible() {
        return isDisplayed(NAV_TAB_SEARCH, 8) || isDisplayed(SEARCH_CONTAINER_LEGACY, 3);
    }

    public SearchPage openSearch() {
        dismissOptionalDialogs();
        if (isDisplayed(NAV_TAB_SEARCH, 5)) {
            click(NAV_TAB_SEARCH);
            dismissOptionalDialogs();
            click(SEARCH_CARD);
        } else {
            click(SEARCH_CONTAINER_LEGACY);
        }
        return new SearchPage(driver);
    }

    public LanguageSettingsPage openLanguageSettings() {
        dismissOptionalDialogs();
        click(NAV_TAB_MORE);
        click(SETTINGS_MENU);
        return new LanguageSettingsPage(driver);
    }
}