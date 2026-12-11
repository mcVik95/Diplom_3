package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    public static final String URL =
            "https://qa-stellarburgers.education-services.ru/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By loginButton =
            By.xpath("//button[text()='Войти в аккаунт']");

    private final By loginHeader =
            By.xpath("//h2[text()='Вход']");

    private final By bunsTab =
            By.xpath("//div[contains(@class,'tab_tab')][.//span[text()='Булки']]");

    private final By saucesTab =
            By.xpath("//div[contains(@class,'tab_tab')][.//span[text()='Соусы']]");

    private final By fillingsTab =
            By.xpath("//div[contains(@class,'tab_tab')][.//span[text()='Начинки']]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(URL);
    }

    @Step("Нажать кнопку «Войти в аккаунт»")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Проверить отображение заголовка «Вход»")
    public boolean isLoginHeaderDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginHeader)
        ).isDisplayed();
    }

    @Step("Выбрать вкладку «Булки»")
    public void clickBunsTab() {
        selectTab(bunsTab);
    }

    @Step("Выбрать вкладку «Соусы»")
    public void clickSaucesTab() {
        selectTab(saucesTab);
    }

    @Step("Выбрать вкладку «Начинки»")
    public void clickFillingsTab() {
        selectTab(fillingsTab);
    }

    @Step("Выбрать вкладку конструктора")
    private void selectTab(By tab) {
        wait.until(ExpectedConditions.elementToBeClickable(tab)).click();

        wait.until(
                ExpectedConditions.attributeContains(
                        tab, "class", "tab_tab_type_current"
                )
        );
    }

    @Step("Проверить, что вкладка «Булки» активна")
    public boolean isBunsTabActive() {
        return isTabActive(bunsTab);
    }

    @Step("Проверить, что вкладка «Соусы» активна")
    public boolean isSaucesTabActive() {
        return isTabActive(saucesTab);
    }

    @Step("Проверить, что вкладка «Начинки» активна")
    public boolean isFillingsTabActive() {
        return isTabActive(fillingsTab);
    }

    @Step("Проверить, что выбранная вкладка активна")
    private boolean isTabActive(By tab) {
        return wait.until(
                ExpectedConditions.attributeContains(
                        tab, "class", "tab_tab_type_current"
                )
        );
    }
}