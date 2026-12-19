package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class OnboardingPage extends BaseMobilePage {
    private static final By SKIP_BUTTON_ID = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private static final By SKIP_BUTTON_TEXT = AppiumBy.androidUIAutomator(
            "new UiSelector().textMatches(\"(?i)skip|пропустить\")");
    private static final By NEXT_BUTTON_DESC = AppiumBy.androidUIAutomator(
            "new UiSelector().descriptionMatches(\"(?i)вперёд|вперед|next|continue|начнём|начать|get started\")");
    private static final By NAV_TAB_HOME = AppiumBy.id("org.wikipedia:id/nav_tab_home");

    public OnboardingPage(AndroidDriver driver) {
        super(driver);
    }

    public MainFeedPage skipIfDisplayed() {
        // Если уже на главном экране — сразу возвращаем его
        if (isDisplayed(NAV_TAB_HOME, 4)) {
            return new MainFeedPage(driver);
        }
        // Если показана старая кнопка Skip/Пропустить
        if (isDisplayed(SKIP_BUTTON_ID, 2)) {
            click(SKIP_BUTTON_ID);
            return new MainFeedPage(driver);
        }
        if (isDisplayed(SKIP_BUTTON_TEXT, 1)) {
            click(SKIP_BUTTON_TEXT);
            return new MainFeedPage(driver);
        }
        // Новый пошаговый онбординг Wikipedia 50622 (кнопка "Вперёд")
        for (int i = 0; i < 6; i++) {
            if (isDisplayed(NAV_TAB_HOME, 1)) {
                break;
            }
            if (isDisplayed(NEXT_BUTTON_DESC, 1)) {
                click(NEXT_BUTTON_DESC);
            } else {
                clickIfPresent(SKIP_BUTTON_TEXT, 1);
            }
        }
        return new MainFeedPage(driver);
    }
}