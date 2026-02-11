import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

class PatternEngine {
    private final Map<String, Pattern> patterns = new HashMap<>();

    String EMAIL_REGEX = "[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]{2,}";
    String PHONE_REGEX = "\\b\\d{10}\\b";
    String CREDIT_CARD_REGEX = "\\b(?:\\d[ -]*?){13,16}\\b";
    String MALICIOUS_REGEX = "(?i)(password\\s*=|api[_-]?key|Runtime\\.getRuntime|eval\\(|cmd\\.exe|/bin/sh|Base64\\.getDecoder)";

    public PatternEngine() {
        patterns.put("EMAIL", Pattern.compile(EMAIL_REGEX));
        patterns.put("PHONE", Pattern.compile(PHONE_REGEX));
        patterns.put("CREDIT CARD", Pattern.compile(CREDIT_CARD_REGEX));
        patterns.put("MALICIOUS", Pattern.compile(MALICIOUS_REGEX));
    }

    public List<String> scanLine(String line) {
        List<String> matches = new ArrayList<>();
        for (var entry : patterns.entrySet()) {
            if (entry.getValue().matcher(line).find()) {
                matches.add(entry.getKey());
            }
        }
        return matches;
    }
}
