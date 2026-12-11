package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.PersonalAccountPage;
import pages.RegistrationPage;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Переход на страницу входа с главной страницы")
    @Description("Проверяем открытие страницы входа после нажатия кнопки «Войти в аккаунт»")
    public void shouldOpenLoginPageFromMainPage() {
        PersonalAccountPage personalAccountPage =
                new PersonalAccountPage(driver);
        MainPage mainPage = new MainPage(driver);

        personalAccountPage.logout();
        mainPage.open();
        mainPage.clickLoginButton();

        assertTrue("Не открылась страница входа",
                mainPage.isLoginHeaderDisplayed());
    }

    @Test
    @DisplayName("Переход на страницу входа через личный кабинет")
    @Description("Проверяем открытие страницы входа после нажатия кнопки личного кабинета")
    public void shouldOpenLoginPageFromPersonalAccount() {
        PersonalAccountPage personalAccountPage =
                new PersonalAccountPage(driver);

        personalAccountPage.logout();
        personalAccountPage.clickPersonalAccountButton();

        assertTrue("Не открылась страница входа через личный кабинет",
                personalAccountPage.isLoginHeaderDisplayed());
    }

    @Test
    @DisplayName("Переход на страницу входа из формы регистрации")
    @Description("Проверяем переход на страницу входа по ссылке из формы регистрации")
    public void shouldOpenLoginPageFromRegistrationForm() {
        PersonalAccountPage personalAccountPage =
                new PersonalAccountPage(driver);
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        personalAccountPage.logout();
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
        PersonalAccountPage personalAccountPage =
                new PersonalAccountPage(driver);
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        personalAccountPage.logout();
        mainPage.open();
        mainPage.clickLoginButton();
        registrationPage.clickForgotPasswordLink();
        registrationPage.clickLoginLink();

        assertTrue("Не открылась страница входа через восстановление пароля",
                mainPage.isLoginHeaderDisplayed());
    }

    @Test
    @DisplayName("Успешный вход в аккаунт")
    @Description("Проверяем вход с данными пользователя, зарегистрированного через API")
    public void shouldLoginSuccessfully() {
        PersonalAccountPage personalAccountPage =
                new PersonalAccountPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        personalAccountPage.logout();

        loginPage.enterEmail(testUser.getEmail());
        loginPage.enterPassword(testUser.getPassword());
        loginPage.clickLoginButton();

        personalAccountPage.clickPersonalAccountButton();

        assertTrue("После авторизации не открылся личный кабинет",
                personalAccountPage.isProfileDisplayed());
    }
}