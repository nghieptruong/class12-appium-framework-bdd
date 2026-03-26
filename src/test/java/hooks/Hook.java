package hooks;

import drivers.DriverFactory;
import drivers.DriverManager;
import drivers.DriverManagerFactory;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.ConfigManager;

public class Hook {

    protected static final Logger LOG = LogManager.getLogger(Hook.class);

    @BeforeAll
    public static void beforeAll() {
        ConfigManager.loadProperties();
        String platform = ConfigManager.getProperty("platform");
        LOG.info(platform);
        DriverManager driverManager = DriverManagerFactory.getDriverManager(platform);

        driverManager.createDriver();
        AppiumDriver driver = driverManager.getDriver();
        DriverFactory.setDriverThreadLocal(driver);
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        LOG.info("Scenario: " + scenario.getName());
    }

    @BeforeStep
    public void beforeStep() {

    }

    @AfterStep
    public void afterStep() {

    }

    @After
    public void afterScenario(Scenario scenario) {
        LOG.info("Finished - Scenario: " + scenario.getName() + " - " + scenario.getStatus());
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            if (scenario.isFailed()) {
                //capture screenshot
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
        }
    }

    @AfterAll
    public static void afterAll() {
        WebDriver driver = DriverFactory.getDriver();
        if(driver != null) {
            driver.quit();
        }
        DriverFactory.removeDriverThreadLocal();
    }
}
