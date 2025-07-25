package Project_Base; // IMPORTANT: Ensure this package name matches your setup (e.g., Project_Base)

import Project_Config.ConfigReader; // IMPORTANT: Ensure this import matches your ConfigReader's package
import Project_Drivers.DriverManager; // IMPORTANT: Ensure this import matches your DriverManager's package
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * BaseTest class serves as the foundation for all test classes in the framework.
 * It contains common setup and teardown methods using TestNG annotations.
 * This class ensures that a WebDriver instance is initialized before each test method
 * and quit after each test method, providing a clean state for every test.
 */
public class BaseTest {

    public static final Logger logger = LogManager.getLogger(BaseTest.class);

    /**
     * Setup method executed before each test method.
     * It loads configuration properties, initializes the WebDriver using DriverManager,
     * and navigates to the base URL defined in config.properties.
     */

    @BeforeMethod
    public void setup() {
            logger.info("Setting up test environment...");

            // Load properties (like browser, base.url)
            ConfigReader.loadProperties();

            // Initialize WebDriver using Singleton + Factory design patterns
            DriverManager.initDriver();

            // Get the base URL from config
            String baseUrl = ConfigReader.getProperty("base.url");
            if (baseUrl != null && !baseUrl.isEmpty()) {
                DriverManager.getDriver().get(baseUrl);
                logger.info("Navigated to URL: " + baseUrl);
            } else {
                logger.error("Base URL is not configured. Please check config.properties.");
            }
        }

        /**
         * Teardown method executed after each test method.
         * It quits the WebDriver instance, ensuring that browser resources are released.
         */
    @AfterMethod
    public void teardown() {
        logger.info("Tearing down test environment...");
        DriverManager.quitDriver(); // Quit the WebDriver instance
        logger.info("Test environment torn down successfully.");
    }
}
