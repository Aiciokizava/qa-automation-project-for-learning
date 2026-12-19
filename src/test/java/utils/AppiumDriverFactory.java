package utils;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class AppiumDriverFactory {
    private AppiumDriverFactory() {
    }

    public static AndroidDriver createAndroidDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigReader.get("android.platformName"))
                .setAutomationName(ConfigReader.get("android.automationName"))
                .setDeviceName(ConfigReader.get("android.deviceName"))
                .setAppPackage(ConfigReader.get("android.appPackage"))
                .setAppActivity(ConfigReader.get("android.appActivity"))
                .setAutoGrantPermissions(true)
                .setNoReset(ConfigReader.getBoolean("android.noReset", true))
                .setNewCommandTimeout(Duration.ofSeconds(120));

        String udid = ConfigReader.get("android.udid");
        if (!udid.isEmpty()) {
            options.setUdid(udid);
        }
        String platformVersion = ConfigReader.get("android.platformVersion");
        if (!platformVersion.isEmpty()) {
            options.setPlatformVersion(platformVersion);
        }
        options.setCapability("appium:disableWindowAnimation", true);
        options.setCapability("appium:ignoreHiddenApiPolicyError", true);
        options.setCapability("appium:skipServerInstallation",
                ConfigReader.getBoolean("android.skipServerInstallation", false));
        options.setCapability("appium:skipDeviceInitialization",
                ConfigReader.getBoolean("android.skipDeviceInitialization", false));

        String serverUrl = ConfigReader.get("appium.server.url");
        try {
            return new AndroidDriver(new URL(serverUrl), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Некорректный URL Appium-сервера: " + serverUrl, e);
        }
    }
}