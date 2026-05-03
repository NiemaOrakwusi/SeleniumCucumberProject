package pages;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ServicesSection extends BasePage {
    public static final By SERVICES_HEADING = By.xpath(
            "//h2[contains(., 'Cybersecurity services') or contains(., 'cybersecurity')] | //*[self::h1 or self::h2][contains(., 'services') and contains(., 'Cyber')]");

    public ServicesSection(WebDriver driver) {
        super(driver);
    }

    public boolean servicesBlockVisible() {
        try {
            WebElement h = waits.untilVisible(SERVICES_HEADING);
            el.scrollIntoView(h);
            return h.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
