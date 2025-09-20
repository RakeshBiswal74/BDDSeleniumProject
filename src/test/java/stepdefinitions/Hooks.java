package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Hooks {
    public static WebDriver driver;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fOptions = new FirefoxOptions();
                driver = new FirefoxDriver(fOptions);
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions eOptions = new EdgeOptions();
                driver = new EdgeDriver(eOptions);
                break;
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions cOptions = new ChromeOptions();
                cOptions.addArguments("--disable-extensions");
                cOptions.addArguments("--remote-allow-origins=*");
                driver = new ChromeDriver(cOptions);
        }
        driver.manage().window().maximize();
    }
    public static void takeScreenshot(String name) {
        if (driver != null) {
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
                String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
                String screenshotDir = "target/cucumber-reports/screenshots/";
                Files.createDirectories(Paths.get(screenshotDir));
                String screenshotPath = screenshotDir + name.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
                Files.write(Paths.get(screenshotPath), screenshot);
                System.out.println("Screenshot saved: " + screenshotPath);
            } catch (Exception e) {
                System.err.println("Failed to capture screenshot: " + e.getMessage());
            }
        }
    }
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && driver != null) {
            try {
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                String screenshotDir = "target/cucumber-html-reports/screenshots/";
                Files.createDirectories(Paths.get(screenshotDir));
                String screenshotPath = screenshotDir + scenario.getName().replaceAll("[^a-zA-Z0-9]", "_") + ".png";
                Files.copy(screenshot.toPath(), Paths.get(screenshotPath));
                scenario.attach(Files.readAllBytes(Paths.get(screenshotPath)), "image/png", "Screenshot");
            } catch (IOException e) {
                System.out.println("Failed to capture screenshot: " + e.getMessage());
            }
        }
        if (driver != null) {
            driver.quit();
        }
    }
 }