package core;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.Scenario;

public final class TestContext {
    private static final ThreadLocal<Scenario> SCENARIO = new ThreadLocal<>();

    private TestContext() {
    }

    public static WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    public static void setScenario(Scenario scenario) {
        SCENARIO.set(scenario);
    }

    public static Scenario getScenario() {
        return SCENARIO.get();
    }

    public static void clearScenario() {
        SCENARIO.remove();
    }
}
