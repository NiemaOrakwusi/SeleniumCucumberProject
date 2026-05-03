package pages;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class FooterComponent extends BasePage {
    public static final By FOOTER = By.cssSelector("footer, [role='contentinfo']");

    public FooterComponent(WebDriver driver) {
        super(driver);
    }

    public WebElement footer() {
        return waits.untilVisible(FOOTER);
    }

    public boolean footerVisible() {
        try {
            return footer().isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public List<WebElement> footerLinks() {
        WebElement foot = driver.findElement(FOOTER);
        return foot.findElements(By.cssSelector("a[href]"));
    }

    public boolean containsEmailReference() {
        String footText = driver.findElement(FOOTER).getText();
        String page = driver.getPageSource();
        return textHasDgxEmail(footText) || textHasDgxEmail(page);
    }

    private static boolean textHasDgxEmail(String text) {
        if (text == null) {
            return false;
        }
        return text.contains("info@dynamgenix.com") || text.contains("sales@dynamgenix.com");
    }
}
