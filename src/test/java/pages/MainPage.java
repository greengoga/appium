package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

public class MainPage {
    private final AndroidDriver driver;
    private static final String PKG = "ru.netology.testing.uiautomator";

    public MainPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private WebElement input()       { return driver.findElement(AppiumBy.id(PKG + ":id/userInput")); }
    private WebElement btnChange()   { return driver.findElement(AppiumBy.id(PKG + ":id/buttonChange")); }
    private WebElement btnActivity() { return driver.findElement(AppiumBy.id(PKG + ":id/buttonActivity")); }
    private WebElement changedText() { return driver.findElement(AppiumBy.id(PKG + ":id/textToBeChanged")); }

    public void type(String text)    { input().clear(); input().sendKeys(text); }
    public void tapChange()          { btnChange().click(); }
    public void tapOpenActivity()    { btnActivity().click(); }
    public String getChangedText()   { return changedText().getText(); }
}