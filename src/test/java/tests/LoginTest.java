package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.PersonalAccountPage;
import pages.RegistrationPage;

import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Переход на страницу входа с главной страницы")
    @Description("Проверяем открытие страницы входа после нажатия кнопки «Войти в аккаунт»")
    public void shouldOpenLoginPageFromMainPage() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();

        assertTrue("Не открылась страница входа",
                mainPage.isLoginHeaderDisplayed());
    }

    @Test
    @DisplayName("Переход на страницу входа через личный кабинет")
    @Description("Проверяем открытие страницы входа после нажатия кнопки личного кабинета")
    public void shouldOpenLoginPageFromPersonalAccount() {
        MainPage mainPage = new MainPage(driver);
        PersonalAccountPage personalAccountPage =
                new PersonalAccountPage(driver);

        mainPage.open();
        personalAccountPage.clickPersonalAccountButton();

        assertTrue("Не открылась страница входа через личный кабинет",
                personalAccountPage.isLoginHeaderDisplayed());
    }

    @Test
    @DisplayName("Переход на страницу входа из формы регистрации")
    @Description("Проверяем переход на страницу входа по ссылке из формы регистрации")
    public void shouldOpenLoginPageFromRegistrationForm() {
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();
        registrationPage.clickRegisterLink();
        registrationPage.clickLoginLink();

        assertTrue("Не открылась страница входа через форму регистрации",
                mainPage.isLoginHeaderDisplayed());
    }

    @Test
    @DisplayName("Переход на страницу входа из восстановления пароля")
    @Description("Проверяем переход на страницу входа по ссылке из формы восстановления пароля")
    public void shouldOpenLoginPageFromPasswordRecovery() {
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();
        registrationPage.clickForgotPasswordLink();
        registrationPage.clickLoginLink();

        assertTrue("Не открылась страница входа через восстановление пароля",
                mainPage.isLoginHeaderDisplayed());
    }

    @Test
    @DisplayName("Успешный вход в аккаунт")
    @Description("Проверяем регистрацию нового пользователя и вход с его email и паролем")
    public void shouldLoginSuccessfully() {
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage =
                new RegistrationPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        PersonalAccountPage personalAccountPage =
                new PersonalAccountPage(driver);

        String email = "test" + UUID.randomUUID() + "@yandex.ru";
        String password = "123456";

        mainPage.open();
        mainPage.clickLoginButton();
        registrationPage.clickRegisterLink();

        registrationPage.enterName("Тест");
        registrationPage.enterEmail(email);
        registrationPage.enterPassword(password);
        registrationPage.clickRegisterButton();

        assertTrue("После регистрации не открылась страница входа",
                mainPage.isLoginHeaderDisplayed());

        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickLoginButton();

        personalAccountPage.clickPersonalAccountButton();

        assertTrue("После авторизации не открылся личный кабинет",
                personalAccountPage.isProfileDisplayed());
    }
}