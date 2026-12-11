package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.MainPage;
import pages.RegistrationPage;

import io.restassured.response.Response;
import java.util.UUID;

import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Ошибка при регистрации с коротким паролем")
    @Description("Проверяем, что при вводе пароля короче допустимой длины отображается сообщение об ошибке")
    public void shouldShowErrorWhenPasswordIsTooShort() {
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage =
                new RegistrationPage(driver);
        new pages.PersonalAccountPage(driver).logout();

        mainPage.open();
        mainPage.clickLoginButton();
        registrationPage.clickRegisterLink();

        String email = "test" + UUID.randomUUID() + "@yandex.ru";

        registrationPage.enterName("Тест");
        registrationPage.enterEmail(email);
        registrationPage.enterPassword("12345");

        registrationPage.clickRegisterButton();

        assertTrue("Не появилось сообщение о некорректном пароле",
                registrationPage.isErrorMessageDisplayed());
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверяем регистрацию пользователя с корректными данными и переход на страницу входа")
    public void shouldRegisterSuccessfully() {
        MainPage mainPage = new MainPage(driver);
        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        // Выходим из пользователя, созданного в BaseTest
        new pages.PersonalAccountPage(driver).logout();

        mainPage.open();
        mainPage.clickLoginButton();
        registrationPage.clickRegisterLink();

        String email = "test" + java.util.UUID.randomUUID() + "@yandex.ru";
        String password = "123456";
        String name = "Тест";

        registrationPage.enterName(name);
        registrationPage.enterEmail(email);
        registrationPage.enterPassword(password);
        registrationPage.clickRegisterButton();

        assertTrue("После регистрации не открылась страница входа",
                mainPage.isLoginHeaderDisplayed());

        // Получаем токен нового пользователя для последующего удаления
        Response loginResponse = apiClient.loginUser(email, password);
        loginResponse.then().statusCode(200);

        additionalAccessToken =
                loginResponse.jsonPath().getString("accessToken");
    }
}