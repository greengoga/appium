package tests;

import org.junit.Test;
import pages.MainPage;
import pages.SecondPage;

import static org.junit.Assert.assertEquals;

public class ChangeTextTests extends BaseTest {

    @Test
    public void testChangeText() {
        MainPage main = new MainPage(driver);
        main.type("Netology");
        main.tapChange();
        assertEquals("Netology", main.getChangedText());
    }

    @Test
    public void testEmptyInputDoesNotChangeText() {
        MainPage main = new MainPage(driver);
        String before = main.getChangedText();
        main.type("   ");
        main.tapChange();
        assertEquals(before, main.getChangedText());
    }

    @Test
    public void testChangeTextInNewActivity() {
        MainPage main = new MainPage(driver);
        String text = "Netology UI Automator";
        main.type(text);
        main.tapOpenActivity();

        SecondPage second = new SecondPage(driver);
        assertEquals(text, second.getResultText());
    }
}