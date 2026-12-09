package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

    private final WebDriver driver;

    private final By registerLink =
            By.xpath("//a[text()='Зарегистрироваться']");

    private final By loginLink =
            By.xpath("//a[text()='Войти']");

    private final By forgotPasswordLink =
            By.cssSelector("a[href='/forgot-password']");

    private final By nameInput =
            By.xpath("//label[normalize-space()='Имя']/following-sibling::input");

    private final By emailInput =
            By.xpath("//label[normalize-space()='Email']/following-sibling::input");

    private final By passwordInput =
            By.xpath("//label[normalize-space()='Пароль']/following-sibling::input");

    private final By registerButton =
            By.xpath("//button[text()='Зарегистрироваться']");

    private final By errorMessage =
            By.xpath("//*[contains(text(),'Некорректный пароль')]");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }

    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    public void clickForgotPasswordLink() {
        driver.findElement(forgotPasswordLink).click();
    }

    public void enterName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    public boolean isErrorMessageDisplayed() {
        return driver.findElement(errorMessage).isDisplayed();
    }
}
