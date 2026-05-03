package pages;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class NavigationMenu extends BasePage {
    public static final By NAV_ROOT = By.cssSelector("header nav, [role='navigation'], nav");
    public static final By NAV_LINKS = By.cssSelector("header a[href], nav a[href]");
    public static final By MOBILE_TOGGLE = By.cssSelector(
            "button[aria-label*='menu' i], button[aria-label*='Menu' i], [class*='hamburger' i], [data-testid='mobile-menu'], .navbar-toggler");

    public NavigationMenu(WebDriver driver) {
        super(driver);
    }

    public List<WebElement> visibleNavLinks() {
        List<WebElement> links = driver.findElements(NAV_LINKS);
        return links.stream().filter(el::isDisplayed).collect(Collectors.toList());
    }

    public boolean isNavigationPresent() {
        List<WebElement> roots = driver.findElements(NAV_ROOT);
        return roots.stream().anyMatch(el::isDisplayed);
    }

    public WebElement firstLogoOrHomeLink() {
        By primary = By.cssSelector("header a[href*='dynamgenix'], header a[href='/'], header img[alt*='Dynamgenix' i]");
        List<WebElement> candidates = driver.findElements(primary);
        for (WebElement e : candidates) {
            if (e.getTagName().equalsIgnoreCase("img")) {
                try {
                    return e.findElement(By.xpath("ancestor::a[1]"));
                } catch (Exception ignored) {
                }
            } else if (e.isDisplayed()) {
                return e;
            }
        }
        By fallback = By.cssSelector("header a[href]");
        waits.untilVisible(fallback);
        return driver.findElement(fallback);
    }
}
