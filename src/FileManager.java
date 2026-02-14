import java.nio.file.*;
import java.io.IOException;

/**
 * Classe FileManager
 * @author REMARS Eliott
 * @version 1.0
 */
public class FileManager {

    
    /** Méthode qui lit un fichier et retourne son contenu
     * @param filePath
     * @return String
     * @throws IOException
     */
    public static String readFile(String filePath) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }

    /** Méthode qui lit un fichier et retourne son contenu en bytes
     * @param filePath
     * @return byte[]
     * @throws IOException
     */
    public static byte[] readFileBytes(String filePath) throws IOException {
        return Files.readAllBytes(Paths.get(filePath));
    }

    /** Méthode qui écrit un fichier avec des bytes
     * @param filePath
     * @param data
     * @throws IOException
     */
    public static void writeFileBytes(String filePath, byte[] data) throws IOException {
        Files.write(Paths.get(filePath), data);
    }

    /** Méthode qui écrit un fichier en texte
     * @param filePath
     * @param data
     * @throws IOException
     */
    public static void writeFile(String filePath, String data) throws IOException {
        Files.write(Paths.get(filePath), data.getBytes());
    }

}