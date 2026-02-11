import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DeleteInfectedFile {
    public static void deleteFile(Path file) throws IOException {
        Files.deleteIfExists(file);
    }
}
