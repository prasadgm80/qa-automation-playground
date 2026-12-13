package utilities;

import base.DriverFactory;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Builds an Extent HTML report at {@code target/extent-report/index.html}, with a screenshot on
 * failure. Safe for parallel execution (one ExtentTest per thread).
 */
public class ExtentListener implements ITestListener, ISuiteListener {
    private static final Logger log = LoggerFactory.getLogger(ExtentListener.class);
    private static final ExtentReports EXTENT = new ExtentReports();
    private static final ThreadLocal<ExtentTest> CURRENT = new ThreadLocal<>();

    static {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report/index.html");
        spark.config().setReportName("Selenium UI Automation");
        spark.config().setDocumentTitle("Selenium UI Automation Report");
        EXTENT.attachReporter(spark);
        EXTENT.setSystemInfo("Browser", System.getenv().getOrDefault("BROWSER", "default"));
    }

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        Object[] params = result.getParameters();
        if (params != null && params.length > 0) {
            name += " " + java.util.Arrays.toString(params);
        }
        CURRENT.set(EXTENT.createTest(name, result.getMethod().getDescription()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTest test = CURRENT.get();
        if (test != null) {
            test.pass("Passed");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = CURRENT.get();
        if (test == null) {
            return;
        }
        String screenshot = captureScreenshot();
        if (screenshot != null) {
            test.fail(result.getThrowable(),
                    MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
        } else {
            test.fail(result.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = CURRENT.get();
        if (test == null) {
            onTestStart(result);
            test = CURRENT.get();
        }
        test.skip(result.getThrowable() != null ? result.getThrowable().toString() : "Skipped");
    }

    @Override
    public void onFinish(ISuite suite) {
        EXTENT.flush();
        log.info("[Extent] report written to target/extent-report/index.html");
    }

    private String captureScreenshot() {
        WebDriver driver = DriverFactory.getDriverOrNull();
        if (!(driver instanceof TakesScreenshot shooter)) {
            return null;
        }
        try {
            return shooter.getScreenshotAs(OutputType.BASE64);
        } catch (WebDriverException e) {
            log.warn("Could not capture screenshot: {}", e.getMessage());
            return null;
        }
    }
}
