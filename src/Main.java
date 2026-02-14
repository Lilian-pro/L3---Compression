import java.io.IOException;

import org.apache.commons.cli.*;

//javac -cp lib/commons-cli-1.4.jar -d bin src/*.java -Xlint:unchecked
//java -cp lib/commons-cli-1.4.jar:bin Main --compress -i input.txt -o compressed.bin
//java -cp lib/commons-cli-1.4.jar:bin Main --decompress -i compressed.bin -o output.txt


    public class Main {
        public static void main(String[] args) {
            Options options = new Options();
            options.addOption("c", "compress", false, "Compresser un fichier");
            options.addOption("d", "decompress", false, "Décompresser un fichier");
            options.addOption("i", "input", true, "Chemin du fichier d'entrée");
            options.addOption("o", "output", true, "Chemin du fichier de sortie");
            CommandLineParser parser = new DefaultParser();
        try {
            CommandLine cmd = parser.parse(options, args);
            String inputFile = cmd.getOptionValue("i");
            String outputFile = cmd.getOptionValue("o");
            if (cmd.hasOption("c")) {
                // Compression
                String data = FileManager.readFile(inputFile);
                HuffmanCompression compressor = new HuffmanCompression();
                byte[] compressedData = compressor.compress(data);
                FileManager.writeFileBytes(outputFile, compressedData);
                System.out.println("Fichier compressé : " + outputFile);
            } else if (cmd.hasOption("d")) {
                // Décompression
                byte[] compressedData = FileManager.readFileBytes(inputFile);
                HuffmanCompression compressor = new HuffmanCompression();
                String decompressedData = compressor.decompress(compressedData);
                FileManager.writeFile(outputFile, decompressedData);
                System.out.println("Fichier décompressé : " + outputFile);
            } else {
                System.out.println("Veuillez spécifier une option : --compress ou --d");
            }
        } catch (ParseException | IOException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }
}