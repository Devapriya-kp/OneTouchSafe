package app;

import crypto.AESService;
import crypto.CryptoService;
import file.FileProcessor;
import file.FolderScanner;
import java.io.File;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Setup
            CryptoService cryptoService = new AESService();
            FileProcessor processor = new FileProcessor(cryptoService);
            FolderScanner scanner = new FolderScanner();

            // Test folders
File inputFolder = new File(System.getProperty("user.dir"), "test_input");
            File encryptedFolder = new File(System.getProperty("user.dir"), "test_encrypted");
File decryptedFolder = new File(System.getProperty("user.dir"), "test_decrypted");

            // Password
            String password = "TestPassword123"; // strong password

            System.out.println("Scanning files...");
            List<File> files = scanner.scanFolder(inputFolder);
            System.out.println("Files found: " + files.size());

            // Encrypt
            System.out.println("Encrypting...");
            processor.encryptFiles(files, password, encryptedFolder);
            System.out.println("Encryption completed.");

            // Scan encrypted files
            List<File> encryptedFiles = scanner.scanFolder(encryptedFolder);

            // Decrypt
            System.out.println("Decrypting...");
            processor.decryptFiles(encryptedFiles, password, decryptedFolder);
            System.out.println("Decryption completed.");

            System.out.println(" TEST SUCCESSFUL");

        } catch (Exception e) {
            System.out.println(" TEST FAILED");
            e.printStackTrace();
        }
    }
}
