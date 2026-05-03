package pages;

import core.BasePage;
import core.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {
    public static final By HERO_HEADING = By.xpath(
            "//h1[contains(., 'Cyber risk') or contains(., 'cyber risk') or contains(., 'vulnerability')]");
    public static final By PRIMARY_CTA = By.partialLinkText("Talk to Dynamgenix");
    private final HeaderComponent header;
    private final FooterComponent footer;
    private final ServicesSection services;
    private final ContactSection contact;

    public HomePage(WebDriver driver) {
        super(driver);
        this.header = new HeaderComponent(driver);
        this.footer = new FooterComponent(driver);
        this.services = new ServicesSection(driver);
        this.contact = new ContactSection(driver);
    }

    public void open() {
        driver.get(ConfigReader.getBaseUrl());
    }

    public String title() {
        return driver.getTitle();
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean loadedWithDynamgenixBranding() {
        String t = title();
        String u = currentUrl();
        return (t != null && t.toLowerCase().contains("dynamgenix"))
                && (u != null && u.contains("dynamgenix.com"));
    }

    public boolean heroVisible() {
        try {
            WebElement h = waits.untilVisible(HERO_HEADING);
            el.scrollIntoView(h);
            return h.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public WebElement primaryCallToAction() {
        return waits.untilClickable(PRIMARY_CTA);
    }

    public boolean primaryCtaReachable() {
        try {
            WebElement cta = primaryCallToAction();
            el.scrollIntoView(cta);
            return cta.isDisplayed() && cta.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public HeaderComponent header() {
        return header;
    }

    public FooterComponent footer() {
        return footer;
    }

    public ServicesSection services() {
        return services;
    }

    public ContactSection contact() {
        return contact;
    }

    public boolean noHorizontalOverflow() {
        Object res = ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                        "return Math.abs(document.documentElement.scrollWidth - document.documentElement.clientWidth) < 4;");
        return Boolean.TRUE.equals(res);
    }
}
