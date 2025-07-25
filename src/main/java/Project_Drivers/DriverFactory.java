package Project_Drivers; // IMPORTANT: Ensure this package name matches your setup (e.g., Project_Drivers)

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

/**
 * DriverFactory class implements the Factory Design Pattern.
 * It provides a centralized way to create different WebDriver instances
 * (Chrome, Firefox, Edge) based on the browser name provided.
 * This pattern helps to decouple the client code (where WebDriver is used)
 * from the concrete implementations of WebDriver, making it easy to add
 * support for new browsers or change browser configurations.
 */
public class DriverFactory {

    /**
     * Private constructor to prevent instantiation of this utility class.
     * This class is designed to be used with static methods only.
     */
    private DriverFactory() {
        // No instantiation
    }

    /**
     * Creates and returns a WebDriver instance based on the specified browser name.
     *
     * @param browser The name of the browser (e.g., "chrome", "firefox", "edge").
     * @return A new WebDriver instance.
     * @throws IllegalArgumentException If an unsupported browser name is provided.
     */
    public static WebDriver createDriver(String browser) {
        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "chrome":
                // Setup ChromeDriver using WebDriverManager
                WebDriverManager.chromedriver().setup();
                // Optional: Configure ChromeOptions for headless mode or other settings
                ChromeOptions chromeOptions = new ChromeOptions();
                // chromeOptions.addArguments("--headless"); // Uncomment for headless execution
                // chromeOptions.addArguments("--window-size=1920,1080"); // Set window size for headless
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                // Setup FirefoxDriver using WebDriverManager
                WebDriverManager.firefoxdriver().setup();
                // Optional: Configure FirefoxOptions
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                // firefoxOptions.addArguments("--headless"); // Uncomment for headless execution
                driver = new FirefoxDriver(firefoxOptions);
                break;
            case "edge":
                // Setup EdgeDriver using WebDriverManager
                WebDriverManager.edgedriver().setup();
                // Optional: Configure EdgeOptions
                EdgeOptions edgeOptions = new EdgeOptions();
                // edgeOptions.addArguments("--headless"); // Uncomment for headless execution
                driver = new EdgeDriver(edgeOptions);
                break;
            default:
                // Throw an exception if an unsupported browser is requested
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
        return driver;
    }
}