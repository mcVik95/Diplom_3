package tests;

import org.junit.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.MainPage;
import pages.RegistrationPage;

import java.time.Duration;
import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {
    @Test
    public void shouldShowErrorWhenPasswordIsTooShort() {
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();
        registrationPage.clickRegisterLink();

        String email = "test" + UUID.randomUUID() + "@yandex.ru";

        registrationPage.enterName("Тест");
        registrationPage.enterEmail(email);
        registrationPage.enterPassword("12345");

        registrationPage.clickRegisterButton();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(5));

        boolean errorDisplayed = wait.until(
                webDriver -> registrationPage.isErrorMessageDisplayed());

        assertTrue("Не появилось сообщение о некорректном пароле",
                errorDisplayed);
    }
    @Test
    public void shouldRegisterSuccessfully() {
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();
        registrationPage.clickRegisterLink();

        String email = "test" + UUID.randomUUID() + "@yandex.ru";

        registrationPage.enterName("Тест");
        registrationPage.enterEmail(email);
        registrationPage.enterPassword("123456");

        registrationPage.clickRegisterButton();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        boolean loginPageDisplayed = wait.until(
                webDriver -> mainPage.isLoginHeaderDisplayed());

        assertTrue("После регистрации не открылась страница входа",
                loginPageDisplayed);
    }
}
