import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReportManager {
    List<ScanResult> results = new ArrayList<>();

    void add(ScanResult r) {
        results.add(r);
    }

    int countInfectedFiles(){
        Set<Path> files = new HashSet<>();
        for (ScanResult scanResult : results) {
            files.add(scanResult.file);
        }
        return files.size();
    }

    void printSummary() {
        int infectedFiles = countInfectedFiles();
        System.out.println("Total infected files: " + infectedFiles);
    }

    void printReport() {
        for (ScanResult r : results) {
            System.out.println(r);
        }
    }

    void exportReport() throws IOException {
        BufferedWriter writer = Files.newBufferedWriter(Paths.get("audit_log.txt"));
        for (ScanResult r : results) {
            writer.write(r.toString());
            writer.newLine();
        }
        writer.close();
    }
}
