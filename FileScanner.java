// import java.util.Scanner;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileScanner {
    
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the directory path: ");
        // String pathname = sc.nextLine();
        Path root = Paths.get("D:/WDA2/File Searching/root");
        
        // Scan all the files and get report
        ScanFiles sf = new ScanFiles();
        sf.search(root);
    }
}
