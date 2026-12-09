package pages;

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

    public void open() {
        driver.get(URL);
    }

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public boolean isLoginHeaderDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginHeader)
        ).isDisplayed();
    }

    public void clickBunsTab() {
        selectTab(bunsTab);
    }

    public void clickSaucesTab() {
        selectTab(saucesTab);
    }

    public void clickFillingsTab() {
        selectTab(fillingsTab);
    }

    private void selectTab(By tab) {
        wait.until(ExpectedConditions.elementToBeClickable(tab)).click();

        wait.until(
                ExpectedConditions.attributeContains(
                        tab, "class", "tab_tab_type_current"
                )
        );
    }

    public boolean isBunsTabActive() {
        return isTabActive(bunsTab);
    }

    public boolean isSaucesTabActive() {
        return isTabActive(saucesTab);
    }

    public boolean isFillingsTabActive() {
        return isTabActive(fillingsTab);
    }

    private boolean isTabActive(By tab) {
        return driver.findElement(tab)
                .getAttribute("class")
                .contains("tab_tab_type_current");
    }
}