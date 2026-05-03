package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.nio.file.Path;

public final class ExtentReportManager {
    private static final Object LOCK = new Object();
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private ExtentReportManager() {
    }

    public static void init() {
        synchronized (LOCK) {
            if (extent == null) {
                Path report = Path.of("target", "extent-report.html");
                ExtentSparkReporter spark = new ExtentSparkReporter(report.toString());
                extent = new ExtentReports();
                extent.attachReporter(spark);
                Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                    synchronized (LOCK) {
                        if (extent != null) {
                            extent.flush();
                        }
                    }
                }));
            }
        }
    }

    public static ExtentTest startTest(String name) {
        init();
        ExtentTest t = extent.createTest(name);
        TEST.set(t);
        return t;
    }

    public static ExtentTest getTest() {
        ExtentTest t = TEST.get();
        if (t == null) {
            throw new IllegalStateException("No Extent test on this thread.");
        }
        return t;
    }

    public static void removeTest() {
        TEST.remove();
    }
}
