package tests;

import org.junit.Test;
import pages.MainPage;
import pages.PersonalAccountPage;
import pages.RegistrationPage;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {
    @Test
    public void shouldOpenLoginPageFromMainPage() {
        MainPage mainPage = new MainPage(driver);

        mainPage.open();
        mainPage.clickLoginButton();

        assertTrue("Не открылась страница входа",
                mainPage.isLoginHeaderDisplayed());
    }
    @Test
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
}
