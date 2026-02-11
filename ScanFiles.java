
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class ScanFiles {
    private Set<Path> infectedFiles = new HashSet<>();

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

            if(regex_matches.size()>0) infectedFiles.add(path);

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
            Scanner sc = new Scanner(System.in);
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

            boolean run = true;
            while(run){
                System.out.println("Choose an action to perform: ");
                System.out.println("(1) Export Report\n(2) Delete All Infected Files\n(3) Exit");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Do you want to export the report? (Y/n) ");
                        if (sc.next().equalsIgnoreCase("y")) {
                            System.out.println("Exporting Report to 'audit_log.txt'...");
                            rm.exportReport();
                            System.out.println("Exported successfully.");
                        }
                        break;

                    case 2:
                        System.out.print("Do you want to delete the infected files? (Y/n) ");
                        if (sc.next().equalsIgnoreCase("y")) {
                            System.out.println("Deleting Infected Files...");
                            for (Path path : infectedFiles) {
                                DeleteInfectedFile.deleteFile(path);
                            }
                            System.out.println("All infected files deleted successfully.");
                        }
                        break;

                    case 3:
                        run = false;
                        break;
                
                    default:
                        System.out.println("Invalid action! Please choose a vaild action to perform.");
                        break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}