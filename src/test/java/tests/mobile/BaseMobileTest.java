package tests.mobile;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.mobile.MainFeedPage;
import pages.mobile.OnboardingPage;
import utils.AppiumDriverFactory;

public abstract class BaseMobileTest {
    protected AndroidDriver driver;
    protected MainFeedPage mainFeedPage;
    private String appPackage;

    @BeforeClass(alwaysRun = true)
    public void setUpClass() {
        appPackage = ConfigReader.get("android.appPackage");
        driver = AppiumDriverFactory.createAndroidDriver();
        mainFeedPage = new OnboardingPage(driver).skipIfDisplayed();
    }

    @BeforeMethod(alwaysRun = true)
    public void resetToMainScreen() {
        if (driver == null) {
            return;
        }
        // Возвращаемся на стартовый экран без пересоздания сессии Appium
        driver.terminateApp(appPackage);
        driver.activateApp(appPackage);
        mainFeedPage = new OnboardingPage(driver).skipIfDisplayed();
    }

    @AfterClass(alwaysRun = true)
    public void tearDownClass() {
        if (driver != null) {
            driver.quit();
        }
    }
}