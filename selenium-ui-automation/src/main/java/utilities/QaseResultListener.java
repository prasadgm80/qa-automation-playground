package utilities;

import io.qameta.allure.TmsLink;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Records the result of every test tagged with {@code @TmsLink("QAP-<id>")} and writes them to
 * {@code target/qase-results.json} in the format of Qase's bulk results API. CI uploads that file
 * to the Qase test run.
 */
public class QaseResultListener implements ITestListener, ISuiteListener {
    private static final Logger log = LoggerFactory.getLogger(QaseResultListener.class);
    private static final Pattern CASE_ID = Pattern.compile("(\\d+)$");
    private static final Path OUTPUT = Path.of("target", "qase-results.json");

    private final List<String> entries = new CopyOnWriteArrayList<>();

    @Override
    public void onTestSuccess(ITestResult result) {
        record(result, "passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        record(result, "failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        record(result, "skipped");
    }

    @Override
    public void onFinish(ISuite suite) {
        try {
            Files.createDirectories(OUTPUT.getParent());
            Files.writeString(OUTPUT, "{\"results\":[" + String.join(",", entries) + "]}",
                    StandardCharsets.UTF_8);
            log.info("[Qase] wrote {} result(s) to {}", entries.size(), OUTPUT);
        } catch (IOException e) {
            log.warn("[Qase] could not write results: {}", e.getMessage());
        }
    }

    private void record(ITestResult result, String status) {
        Method method = result.getMethod().getConstructorOrMethod().getMethod();
        TmsLink link = method.getAnnotation(TmsLink.class);
        if (link == null) {
            return;
        }
        Matcher m = CASE_ID.matcher(link.value());
        if (!m.find()) {
            return;
        }
        long timeMs = result.getEndMillis() - result.getStartMillis();
        StringBuilder comment = new StringBuilder(result.getName());
        Object[] params = result.getParameters();
        if (params != null && params.length > 0) {
            comment.append(" [");
            for (int i = 0; i < params.length; i++) {
                comment.append(i == 0 ? "" : ", ").append(params[i]);
            }
            comment.append("]");
        }
        Throwable error = result.getThrowable();
        if (error != null) {
            comment.append(" - ").append(error.getMessage());
        }
        entries.add("{\"case_id\":" + m.group(1)
                + ",\"status\":\"" + status + "\""
                + ",\"time_ms\":" + timeMs
                + ",\"comment\":\"" + escape(comment.toString()) + "\"}");
    }

    private static String escape(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> sb.append(c < 0x20 ? " " : String.valueOf(c));
            }
        }
        return sb.length() > 2000 ? sb.substring(0, 2000) : sb.toString();
    }
}
