package core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static WebDriver getDriver() {
        WebDriver d = DRIVER.get();
        if (d == null) {
            throw new IllegalStateException("No driver on this thread. Call createDriver first.");
        }
        return d;
    }

    public static WebDriver createDriver() {
        if (DRIVER.get() != null) {
            return DRIVER.get();
        }
        WebDriver driver = buildDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getImplicitWaitSeconds()));
        DRIVER.set(driver);
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
            DRIVER.remove();
        }
    }

    private static WebDriver buildDriver() {
        String browser = ConfigReader.getBrowser();
        boolean mobile = ConfigReader.isMobileEmulation();
        boolean headless = ConfigReader.isHeadless();

        return switch (browser) {
            case "edge" -> buildEdge(mobile, headless);
            default -> buildChrome(mobile, headless);
        };
    }

    private static WebDriver buildChrome(boolean mobile, boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        applyCommonChromeArgs(options, headless);
        if (mobile) {
            Map<String, Object> emulation = new HashMap<>();
            emulation.put("deviceName", ConfigReader.getMobileDeviceName());
            options.setExperimentalOption("mobileEmulation", emulation);
        } else {
            options.addArguments("--start-maximized");
        }
        ChromeDriver driver = new ChromeDriver(options);
        if (mobile) {
            driver.manage().window().setSize(new Dimension(430, 932));
        }
        return driver;
    }

    private static WebDriver buildEdge(boolean mobile, boolean headless) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        if (headless) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--disable-gpu", "--window-size=1920,1080", "--no-sandbox", "--disable-dev-shm-usage");
        if (mobile) {
            Map<String, Object> emulation = new HashMap<>();
            emulation.put("deviceName", ConfigReader.getMobileDeviceName());
            options.setExperimentalOption("mobileEmulation", emulation);
        } else {
            options.addArguments("--start-maximized");
        }
        EdgeDriver driver = new EdgeDriver(options);
        if (mobile) {
            driver.manage().window().setSize(new Dimension(430, 932));
        }
        return driver;
    }

    private static void applyCommonChromeArgs(ChromeOptions options, boolean headless) {
        options.addArguments(
                "--disable-gpu",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--window-size=1920,1080");
        if (headless) {
            options.addArguments("--headless=new");
        }
    }

}
