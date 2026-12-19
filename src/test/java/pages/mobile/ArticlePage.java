package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class ArticlePage extends BaseMobilePage {
    private static final By CLOSE_POPUP_BUTTON = AppiumBy.id("org.wikipedia:id/closeButton");
    private static final By WEB_VIEW = AppiumBy.className("android.webkit.WebView");
    private static final By PAGE_HEADER_TITLE = AppiumBy.id("org.wikipedia:id/page_contents_container");
    private static final By OVERLAY_DISMISS = AppiumBy.androidUIAutomator(
            "new UiSelector().textMatches(\"(?i)got it|no thanks|dismiss|not now|понятно|нет, спасибо|не сейчас|продолжить\")");

    public ArticlePage(AndroidDriver driver) {
        super(driver);
    }

    public void dismissOverlays() {
        clickIfPresent(CLOSE_POPUP_BUTTON, 2);
        clickIfPresent(OVERLAY_DISMISS, 2);
    }

    public boolean isArticleLoaded() {
        dismissOverlays();
        return isDisplayed(WEB_VIEW, 12) || isDisplayed(PAGE_HEADER_TITLE, 5);
    }

    public boolean hasVisibleText(String expectedText) {
        dismissOverlays();
        By byText = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"" + expectedText + "\")");
        if (isDisplayed(byText, 6)) {
            return true;
        }
        By byDesc = AppiumBy.xpath("//*[contains(@text,'" + expectedText + "') or contains(@content-desc,'" + expectedText + "')]");
        return isDisplayed(byDesc, 6);
    }

    public void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        int x = size.width / 2;
        int startY = (int) (size.height * 0.78);
        int endY = (int) (size.height * 0.25);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(450), PointerInput.Origin.viewport(), x, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    public boolean scrollToAnyText(String... candidates) {
        dismissOverlays();
        for (int attempt = 0; attempt < 8; attempt++) {
            for (String candidate : candidates) {
                By locator = AppiumBy.xpath("//*[contains(@text,'" + candidate + "') or contains(@content-desc,'" + candidate + "')]");
                if (!driver.findElements(locator).isEmpty()) {
                    return true;
                }
            }
            swipeUp();
        }
        return false;
    }

    public boolean scrollToElementWithText(String text) {
        WebElement found = scrollToTextContains(text);
        return found.isDisplayed();
    }
}