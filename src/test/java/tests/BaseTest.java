package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.After;
import org.junit.Before;

import java.net.URI;
import java.time.Duration;

public class BaseTest {
    protected AndroidDriver driver;
    protected static final String PKG = "ru.netology.testing.uiautomator";

    @Before
    public void setUp() throws Exception {
        String apkPath = System.getProperty("user.dir")
                + "/sample/app/build/outputs/apk/debug/app-debug.apk";

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("Android Emulator")
                .setApp(apkPath)
                .setAppWaitActivity(".MainActivity")
                .setNoReset(true);

        driver = new AndroidDriver(URI.create("http://127.0.0.1:4723/").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        try {
            driver.activateApp(PKG);
        } catch (Exception ignored) {
        }
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}