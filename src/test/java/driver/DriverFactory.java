package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        String browser = System.getProperty("browser", "chrome");
        ChromeOptions options = new ChromeOptions();

        if ("yandex".equalsIgnoreCase(browser)) {
            String yandexPath = System.getProperty("yandexBinary",
                    "C:\\Users\\admin\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
            options.setBinary(yandexPath);

            String yandexDriverPath = System.getProperty("yandexDriverPath",
                    System.getProperty("user.home") + "\\.cache\\selenium\\chromedriver\\win64\\148.0.7778.178\\chromedriver.exe");
            System.setProperty("webdriver.chrome.driver", yandexDriverPath);
        }

        options.addArguments("--window-size=1400,1000", "--disable-extensions");
        return new ChromeDriver(options);
    }

}
