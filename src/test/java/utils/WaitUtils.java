package utils;

import core.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WaitUtils {
    private final WebDriver driver;
    private final int explicitSec;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        this.explicitSec = ConfigReader.getExplicitWaitSeconds();
    }

    public WebElement untilVisible(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(explicitSec))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement untilClickable(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(explicitSec))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean waitUrlContains(String fragment) {
        return new WebDriverWait(driver, Duration.ofSeconds(explicitSec))
                .until(ExpectedConditions.urlContains(fragment));
    }

    public List<WebElement> untilAllVisible(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(explicitSec))
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }
}
