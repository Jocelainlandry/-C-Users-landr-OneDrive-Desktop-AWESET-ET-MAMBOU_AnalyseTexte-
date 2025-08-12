import java.io.IOException;
import java.nio.file.*;
import java.util.List;

public class FichierUtils {
    public static List<String> lireFichier(String chemin) throws IOException {
        return Files.readAllLines(Paths.get(chemin));
    }
}
