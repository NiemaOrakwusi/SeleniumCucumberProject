package core;

import org.openqa.selenium.WebDriver;
import utils.ElementUtils;
import utils.WaitUtils;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WaitUtils waits;
    protected final ElementUtils el;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waits = new WaitUtils(driver);
        this.el = new ElementUtils(driver);
    }

    public WaitUtils waits() {
        return waits;
    }

    public ElementUtils el() {
        return el;
    }
}
