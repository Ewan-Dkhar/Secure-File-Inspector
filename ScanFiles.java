
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ScanFiles {

    private enum RiskLevel {
        EMAIL("MEDIUM"), PHONE("HIGH"), CREDIT_CARD("HIGH"), MALICIOUS("HIGH");

        private final String riskLevel;

        RiskLevel(String riskLevel){
            this.riskLevel = riskLevel;
        }

        public String getRiskLevel(){
            return this.riskLevel;
        }
    }

    PatternEngine pe = new PatternEngine();
    ReportManager rm = new ReportManager();

    boolean shouldScan(Path path) throws IOException{
        if(Files.isHidden(path)) return false;
        if(!Files.isRegularFile(path)) return false;

        String name = path.toString().toLowerCase();
        return name.endsWith(".txt") || name.endsWith(".log") || name.endsWith(".java") || name.endsWith(".html");
    }

    void scanFile(Path path) throws IOException{
        List<String> lines = Files.readAllLines(path);

        if(lines.size() == 0){
            return;
        }

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            List<String> regex_matches = pe.scanLine(line);

            for (String patternType : regex_matches) {
                String riskLevel = "";
                switch (patternType) {
                    case "EMAIL":
                        riskLevel = RiskLevel.EMAIL.getRiskLevel();
                        break;

                    case "PHONE":
                        riskLevel = RiskLevel.PHONE.getRiskLevel();
                        break;

                    case "CREDIT CARD":
                        riskLevel = RiskLevel.CREDIT_CARD.getRiskLevel();
                        break;

                    case "MALICIOUS":
                        riskLevel = RiskLevel.MALICIOUS.getRiskLevel();
                        break;
                
                    default:
                        riskLevel = "UNDEFINED";
                        break;
                }
                ScanResult result = new ScanResult(path, i+1, patternType, riskLevel, line);
                rm.add(result);
            }
        }
    }

    public void search(Path p){
        try {
            Files.walk(p)
                .forEach(path -> {
                    try {
                        if (shouldScan(path)) {
                            System.out.println("Scanning : "+path);
                            scanFile(path);
                        }
                    } catch (IOException e) {
                        System.err.println("Skipping: " + path);
                    }
                });
            rm.printSummary();
            rm.printReport();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}