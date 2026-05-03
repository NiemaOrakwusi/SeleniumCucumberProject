package pages;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HeaderComponent extends BasePage {
    public static final By HEADER = By.cssSelector("header, [role='banner']");

    private final NavigationMenu navigationMenu;

    public HeaderComponent(WebDriver driver) {
        super(driver);
        this.navigationMenu = new NavigationMenu(driver);
    }

    public NavigationMenu menu() {
        return navigationMenu;
    }

    public boolean headerDisplayed() {
        try {
            return waits.untilVisible(HEADER).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean mobileMenuControlPresent() {
        return !driver.findElements(NavigationMenu.MOBILE_TOGGLE).isEmpty();
    }

    public WebElement mobileMenuToggle() {
        return waits.untilClickable(NavigationMenu.MOBILE_TOGGLE);
    }

    public int headerHeight() {
        WebElement h = driver.findElement(HEADER);
        return h.getRect().getHeight();
    }

    public int mainContentTopOffset() {
        var bodyKids = driver.findElements(By.cssSelector("main, [role='main'], section, #content, .content"));
        if (bodyKids.isEmpty()) {
            return Integer.MAX_VALUE;
        }
        return bodyKids.get(0).getRect().getY();
    }
}
