package pages;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ContactSection extends BasePage {
    public static final By CONTACT_ANCHOR = By.xpath(
            "//*[self::h2 or self::h3][contains(., 'Contact') or contains(., 'Start the Conversation')]");
    public static final By CTA_TALK = By.partialLinkText("Talk to Dynamgenix");
    public static final By CTA_TRIAL = By.partialLinkText("Vuln Pro Scan");
    public static final By SUBMIT = By.xpath(
            "//button[contains(., 'Submit') or contains(., 'submit')] | //input[@type='submit']");

    public ContactSection(WebDriver driver) {
        super(driver);
    }

    public boolean contactAreaVisible() {
        try {
            el.scrollIntoView(waits.untilVisible(CONTACT_ANCHOR));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean primaryTalkCtaVisible() {
        return !driver.findElements(CTA_TALK).isEmpty() && driver.findElement(CTA_TALK).isDisplayed();
    }

    public boolean trialCtaVisible() {
        var els = driver.findElements(CTA_TRIAL);
        return els.stream().anyMatch(WebElement::isDisplayed);
    }

    public boolean submitControlPresent() {
        var subs = driver.findElements(SUBMIT);
        return subs.stream().anyMatch(WebElement::isDisplayed);
    }
}
