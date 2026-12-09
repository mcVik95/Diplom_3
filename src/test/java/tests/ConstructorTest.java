package tests;

import org.junit.Test;
import pages.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {
    @Test
    public void shouldSelectBunsTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        assertTrue("Вкладка «Булки» не стала активной",
                mainPage.isBunsTabActive());
    }
    @Test
    public void shouldSelectSaucesTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickSaucesTab();

        assertTrue("Вкладка «Соусы» не стала активной",
                mainPage.isSaucesTabActive());
    }
    @Test
    public void shouldSelectFillingsTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickFillingsTab();

        assertTrue("Вкладка «Начинки» не стала активной",
                mainPage.isFillingsTabActive());
    }
}
