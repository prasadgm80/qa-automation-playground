package utils;

import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.Result;
import io.cucumber.plugin.event.TestCaseFinished;
import io.cucumber.plugin.event.TestRunFinished;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Records the result of every scenario tagged {@code @QAP_<id>} and writes them to
 * {@code target/qase-results.json} in the format of Qase's bulk results API. CI posts that file
 * to the Qase test run.
 */
public class QaseResultPlugin implements ConcurrentEventListener {

    private static final Logger LOG = LoggerFactory.getLogger(QaseResultPlugin.class);
    private static final Pattern QASE_TAG = Pattern.compile("^@QAP_(\\d+)$");
    private static final Path OUTPUT = Path.of("target", "qase-results.json");

    private final List<String> entries = new CopyOnWriteArrayList<>();

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestCaseFinished.class, this::onTestCaseFinished);
        publisher.registerHandlerFor(TestRunFinished.class, event -> write());
    }

    private void onTestCaseFinished(TestCaseFinished event) {
        for (String tag : event.getTestCase().getTags()) {
            Matcher m = QASE_TAG.matcher(tag);
            if (m.matches()) {
                Result result = event.getResult();
                StringBuilder comment = new StringBuilder(event.getTestCase().getName());
                if (result.getError() != null) {
                    comment.append(" - ").append(result.getError().getMessage());
                }
                entries.add("{\"case_id\":" + m.group(1)
                        + ",\"status\":\"" + toQaseStatus(result) + "\""
                        + ",\"time_ms\":" + result.getDuration().toMillis()
                        + ",\"comment\":\"" + escape(comment.toString()) + "\"}");
            }
        }
    }

    private static String toQaseStatus(Result result) {
        return switch (result.getStatus()) {
            case PASSED -> "passed";
            case SKIPPED, PENDING -> "skipped";
            default -> "failed";
        };
    }

    private void write() {
        try {
            Files.createDirectories(OUTPUT.getParent());
            Files.writeString(OUTPUT, "{\"results\":[" + String.join(",", entries) + "]}",
                    StandardCharsets.UTF_8);
            LOG.info("[Qase] wrote {} result(s) to {}", entries.size(), OUTPUT);
        } catch (IOException e) {
            LOG.warn("[Qase] could not write results: {}", e.getMessage());
        }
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

