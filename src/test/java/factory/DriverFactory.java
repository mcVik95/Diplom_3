package factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class DriverFactory {

    private static final String YANDEX_BROWSER_PATH =
            System.getenv("YANDEX_BROWSER_PATH");

    public static WebDriver createDriver(String browser) {

        if ("chrome".equalsIgnoreCase(browser)) {
            WebDriverManager.chromedriver().setup();
            return new ChromeDriver();
        }

        if ("yandex".equalsIgnoreCase(browser)) {

            if (YANDEX_BROWSER_PATH == null
                    || YANDEX_BROWSER_PATH.isEmpty()) {
                throw new IllegalStateException(
                        "Не задана переменная YANDEX_BROWSER_PATH"
                );
            }

            File browserFile = new File(YANDEX_BROWSER_PATH);

            if (!browserFile.exists()) {
                throw new IllegalStateException(
                        "Яндекс Браузер не найден: "
                                + YANDEX_BROWSER_PATH
                );
            }

            File driverFile = findYandexDriver();

            ChromeOptions options = new ChromeOptions();
            options.setBinary(browserFile);

            ChromeDriverService service =
                    new ChromeDriverService.Builder()
                            .usingDriverExecutable(driverFile)
                            .build();

            return new ChromeDriver(service, options);
        }

        throw new IllegalArgumentException(
                "Неизвестный браузер: " + browser
        );
    }

    private static File findYandexDriver() {

        String executable = System.getProperty("os.name")
                .toLowerCase()
                .contains("win")
                ? "yandexdriver.exe"
                : "yandexdriver";

        String path = System.getenv("PATH");

        if (path != null) {
            for (String directory : path.split(
                    File.pathSeparator)) {

                File file = new File(directory, executable);

                if (file.exists() && file.canExecute()) {
                    return file;
                }
            }
        }

        throw new IllegalStateException(
                "YandexDriver не найден в системной переменной PATH"
        );
    }
}
