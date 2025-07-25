package Project_Drivers; // IMPORTANT: Ensure this package name matches your setup (e.g., Project_Drivers)

import org.openqa.selenium.WebDriver;

import java.time.Duration; // Changed from java.util.concurrent.TimeUnit to java.time.Duration
// import java.util.concurrent.TimeUnit; // Removed this import
import Project_Config.ConfigReader; // IMPORTANT: Ensure this import matches your ConfigReader's package (e.g., Project_Config.ConfigReader)
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * DriverManager class implements the Singleton Design Pattern and manages WebDriver instances.
 * The Singleton pattern ensures that there is only one instance of WebDriver
 * per test execution (or per thread in a multi-threaded setup, though this
 * simple example focuses on a single instance for simplicity).
 * It provides a global point of access to the WebDriver instance.
 */
public class DriverManager {

    // ThreadLocal is used to manage WebDriver instances per thread.
    // This is crucial for parallel test execution to ensure each thread has its own WebDriver.
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static final Logger logger = LogManager.getLogger(DriverManager.class);

    /**
     * Private constructor to prevent instantiation of this class from outside.
     * Enforces the Singleton pattern.
     */
    private DriverManager() {
        // Private constructor
    }

    /**
     * Initializes the WebDriver instance if it's not already initialized for the current thread.
     * It uses the DriverFactory to create the WebDriver based on the browser specified in config.properties.
     * Also sets up implicit waits and maximizes the browser window.
     */
    public static void initDriver() {
        if (driver.get() == null) { // Check if WebDriver instance already exists for the current thread
            ConfigReader.loadProperties(); // Ensure properties are loaded
            String browser = ConfigReader.getProperty("browser");
            // Parse implicit wait time, handle potential NumberFormatException
            int implicitWait = 0;
            try {
                implicitWait = Integer.parseInt(ConfigReader.getProperty("implicit.wait"));
            } catch (NumberFormatException e) {
                logger.error("Invalid 'implicit.wait' value in config.properties. Using default 0 seconds. Error: " + e.getMessage());
            }


            logger.info("Initializing WebDriver for browser: " + browser);
            // Use Factory Pattern to create driver
            WebDriver webDriver = DriverFactory.createDriver(browser);
            webDriver.manage().window().maximize(); // Maximize the browser window
            // Updated implicitlyWait to use Duration.ofSeconds() as required by Selenium 4+
            webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait)); // Set implicit wait
            driver.set(webDriver); // Store the WebDriver instance in ThreadLocal
            logger.info("WebDriver initialized successfully.");
        }
    }

    /**
     * Returns the WebDriver instance for the current thread.
     *
     * @return The WebDriver instance.
     */
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            // If getDriver() is called before initDriver(), initialize it.
            // This might happen if a test method doesn't extend BaseTest or calls getDriver() directly.
            initDriver();
        }
        return driver.get();
    }

    /**
     * Quits the WebDriver instance and removes it from ThreadLocal.
     * This should be called after each test or test suite to clean up browser resources.
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            logger.info("Quitting WebDriver instance.");
            driver.get().quit(); // Close the browser
            driver.remove(); // Remove the WebDriver instance from ThreadLocal
            logger.info("WebDriver instance quit successfully.");
        }
    }
}
