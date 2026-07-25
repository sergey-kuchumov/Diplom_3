package tests;

import org.junit.Test;
import pages.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTabsTest extends BaseTest {

    @Test
    public void bunsTabIsActiveByDefault() {
        MainPage mainPage = new MainPage(driver).open();

        assertTrue(mainPage.isBunsTabActive());
    }

    @Test
    public void clickingSaucesTabMakesItActive() {
        MainPage mainPage = new MainPage(driver).open();

        mainPage.clickSaucesTab();

        assertTrue(mainPage.isSaucesTabActive());
    }

    @Test
    public void clickingFillingsTabMakesItActive() {
        MainPage mainPage = new MainPage(driver).open();

        mainPage.clickFillingsTab();

        assertTrue(mainPage.isFillingsTabActive());
    }

}
