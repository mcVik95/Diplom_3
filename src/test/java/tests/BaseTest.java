package tests;

import api.ApiClient;
import api.TestUser;
import factory.DriverFactory;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.MainPage;
import pages.PersonalAccountPage;

import static org.junit.Assert.assertTrue;

public class BaseTest {

    protected WebDriver driver;
    protected ApiClient apiClient;
    protected TestUser testUser;
    protected String accessToken;
    protected String additionalAccessToken;

    @Before
    public void setUp() {
        apiClient = new ApiClient();
        testUser = new TestUser();

        // Регистрируем пользователя через API
        Response registrationResponse = apiClient.registerUser(
                testUser.getEmail(),
                testUser.getPassword(),
                testUser.getName()
        );

        registrationResponse.then().statusCode(200);

        // Авторизуем пользователя через API
        Response loginResponse = apiClient.loginUser(
                testUser.getEmail(),
                testUser.getPassword()
        );

        loginResponse.then().statusCode(200);
        accessToken = loginResponse.jsonPath().getString("accessToken");

        // Запускаем браузер
        String browser = System.getProperty("browser", "chrome");
        driver = DriverFactory.createDriver(browser);
        driver.manage().window().setSize(new Dimension(1280, 800));

        // Авторизуем пользователя через интерфейс
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterEmail(testUser.getEmail());
        loginPage.enterPassword(testUser.getPassword());
        loginPage.clickLoginButton();

// Открываем личный кабинет
        PersonalAccountPage personalAccountPage =
                new PersonalAccountPage(driver);

        personalAccountPage.clickPersonalAccountButton();

        assertTrue(
                "Пользователь не авторизован",
                personalAccountPage.isProfileDisplayed()
        );
    }

    @After
    public void tearDown() {
        try {
            // Удаляем дополнительного пользователя
            if (additionalAccessToken != null) {
                apiClient.deleteUser(additionalAccessToken)
                        .then()
                        .statusCode(202);
            }
        } finally {
            try {
                // Удаляем основного пользователя
                if (accessToken != null) {
                    apiClient.deleteUser(accessToken)
                            .then()
                            .statusCode(202);
                }
            } finally {
                // Закрываем браузер
                if (driver != null) {
                    driver.quit();
                }
            }
        }
    }
}