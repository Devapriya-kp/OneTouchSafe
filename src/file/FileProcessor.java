package file;

import crypto.CryptoService;
import util.AppException;
import java.io.File;
import java.util.List;

public class FileProcessor {
    private CryptoService cryptoService;
    private String fileExtension = ".enc";

    public FileProcessor(CryptoService cryptoService) {
        this.cryptoService = cryptoService;
    }

    public void encryptFiles(List<File> files, String password, File outputFolder) throws AppException {
        if (files == null || files.isEmpty()) {
            throw new AppException("No files to encrypt");
        }

        if (!outputFolder.exists()) {
            outputFolder.mkdirs();
        }

        int successCount = 0;
        StringBuilder errors = new StringBuilder();

        for (File file : files) {
            try {
                String encryptedFileName = file.getName() + fileExtension;
                File outputFile = new File(outputFolder, encryptedFileName);
                cryptoService.encryptFile(file, outputFile, password);
                successCount++;
            } catch (Exception e) {
                errors.append("Failed to encrypt ").append(file.getName())
                      .append(": ").append(e.getMessage()).append("\n");
            }
        }

        if (successCount == 0) {
            throw new AppException("All encryption operations failed:\n" + errors.toString());
        }
    }

    public void decryptFiles(List<File> files, String password, File outputFolder) throws AppException {
        if (files == null || files.isEmpty()) {
            throw new AppException("No files to decrypt");
        }

        if (!outputFolder.exists()) {
            outputFolder.mkdirs();
        }

        int successCount = 0;
        StringBuilder errors = new StringBuilder();

        for (File file : files) {
            try {
                String decryptedFileName = file.getName();
                if (decryptedFileName.endsWith(fileExtension)) {
                    decryptedFileName = decryptedFileName.substring(0, 
                        decryptedFileName.length() - fileExtension.length());
                }
                
                File outputFile = new File(outputFolder, decryptedFileName);
                cryptoService.decryptFile(file, outputFile, password);
                successCount++;
            } catch (Exception e) {
                errors.append("Failed to decrypt ").append(file.getName())
                      .append(": ").append(e.getMessage()).append("\n");
            }
        }

        if (successCount == 0) {
            throw new AppException("All decryption operations failed:\n" + errors.toString());
        }
    }

    public void setFileExtension(String extension) {
        this.fileExtension = extension.startsWith(".") ? extension : "." + extension;
    }
}