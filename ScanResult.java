import java.nio.file.Path;

public class ScanResult {
    Path file;
    int lineNumber;
    String patternType;
    String riskLevel;
    String matchedText;

    ScanResult(Path file, int lineNumber, String patternType, String riskLevel, String matchedText) {
        this.file = file;
        this.lineNumber = lineNumber;
        this.patternType = patternType;
        this.riskLevel = riskLevel;
        this.matchedText = matchedText;
    }

    @Override
    public String toString() {
        return "[" + patternType + "] " + file + " (line " + lineNumber + ") [" + riskLevel + "] Risk: " + matchedText;
    }
}
