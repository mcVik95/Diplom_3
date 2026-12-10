package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Проверка выбора вкладки «Булки»")
    @Description("Проверяем, что после нажатия на вкладку «Булки» она становится активной")
    public void shouldSelectBunsTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickSaucesTab();
        mainPage.clickBunsTab();

        assertTrue("Вкладка «Булки» не стала активной",
                mainPage.isBunsTabActive());
    }

    @Test
    @DisplayName("Проверка выбора вкладки «Соусы»")
    @Description("Проверяем, что после нажатия на вкладку «Соусы» она становится активной")
    public void shouldSelectSaucesTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickSaucesTab();

        assertTrue("Вкладка «Соусы» не стала активной",
                mainPage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Проверка выбора вкладки «Начинки»")
    @Description("Проверяем, что после нажатия на вкладку «Начинки» она становится активной")
    public void shouldSelectFillingsTab() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickFillingsTab();

        assertTrue("Вкладка «Начинки» не стала активной",
                mainPage.isFillingsTabActive());
    }
}