package core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config/config.properties")) {
            if (is == null) {
                throw new IllegalStateException("config/config.properties missing from classpath.");
            }
            PROPS.load(is);
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) {
            return sys.trim();
        }
        return PROPS.getProperty(key, "").trim();
    }

    public static String getBaseUrl() {
        return get("baseUrl");
    }

    public static String getBrowser() {
        return get("browser").toLowerCase();
    }

    public static String getExecutionMode() {
        return get("executionMode").toLowerCase();
    }

    public static String getMobileDeviceName() {
        return get("mobileDeviceName");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static long getImplicitWaitSeconds() {
        return Long.parseLong(get("implicitWait"));
    }

    public static int getExplicitWaitSeconds() {
        return Integer.parseInt(get("explicitWait"));
    }

    public static boolean screenshotOnFailure() {
        return Boolean.parseBoolean(get("screenshotOnFailure"));
    }

    public static boolean isMobileEmulation() {
        return "mobile".equals(getExecutionMode());
    }
}
