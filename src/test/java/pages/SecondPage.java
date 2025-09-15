package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class SecondPage {
    private final AndroidDriver driver;
    private static final String PKG = "ru.netology.testing.uiautomator";

    public SecondPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public String getResultText() {
        return driver.findElement(AppiumBy.id(PKG + ":id/text")).getText();
    }
}