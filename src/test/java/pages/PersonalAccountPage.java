package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PersonalAccountPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By personalAccountButton =
            By.xpath("//p[text()='Личный Кабинет']");

    private final By loginHeader =
            By.xpath("//h2[text()='Вход']");

    private final By profileHeader =
            By.xpath("//a[text()='Профиль']");

    private final By logoutButton =
            By.xpath("//button[text()='Выход']");

    private final By modalOverlay =
            By.cssSelector("div[class*='Modal_modal_overlay']");

    public PersonalAccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Нажать кнопку «Личный Кабинет»")
    public void clickPersonalAccountButton() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalOverlay));

        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton))
                .click();
    }

    @Step("Проверить отображение заголовка «Вход»")
    public boolean isLoginHeaderDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginHeader)
        ).isDisplayed();
    }

    @Step("Проверить открытие личного кабинета")
    public boolean isProfileDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(profileHeader)
        ).isDisplayed();
    }


    @Step("Выйти из аккаунта")
    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton))
                .click();

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(logoutButton)
        );
    }
}