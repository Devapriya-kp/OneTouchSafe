package crypto;

import util.AppException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.security.SecureRandom;
import java.security.spec.KeySpec;

public class AESService implements CryptoService {
    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final int KEY_SIZE = 256;
    private static final int IV_SIZE = 16;
    private static final int SALT_SIZE = 16;
    private static final int ITERATION_COUNT = 65536;

    @Override
    public byte[] encrypt(byte[] data, String password) throws Exception {
        try {
            // Generate random salt
            byte[] salt = new byte[SALT_SIZE];
            SecureRandom random = new SecureRandom();
            random.nextBytes(salt);

            // Derive key from password
            SecretKey key = generateKey(password, salt);

            // Generate random IV
            byte[] iv = new byte[IV_SIZE];
            random.nextBytes(iv);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            // Encrypt
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, key, ivSpec);
            byte[] encrypted = cipher.doFinal(data);

            // Combine: salt + iv + encrypted data
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            outputStream.write(salt);
            outputStream.write(iv);
            outputStream.write(encrypted);

            return outputStream.toByteArray();
        } catch (Exception e) {
            throw new AppException("Encryption failed: " + e.getMessage(), e);
        }
    }

    @Override
    public byte[] decrypt(byte[] data, String password) throws Exception {
        try {
            ByteArrayInputStream inputStream = new ByteArrayInputStream(data);

            // Extract salt
            byte[] salt = new byte[SALT_SIZE];
            inputStream.read(salt);

            // Extract IV
            byte[] iv = new byte[IV_SIZE];
            inputStream.read(iv);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            // Extract encrypted data
            byte[] encryptedData = new byte[data.length - SALT_SIZE - IV_SIZE];
            inputStream.read(encryptedData);

            // Derive key from password
            SecretKey key = generateKey(password, salt);

            // Decrypt
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
            
            return cipher.doFinal(encryptedData);
        } catch (Exception e) {
            throw new AppException("Decryption failed: Wrong password or corrupted file", e);
        }
    }

    @Override
    public void encryptFile(File inputFile, File outputFile, String password) throws Exception {
        try {
            byte[] fileData = readFile(inputFile);
            byte[] encrypted = encrypt(fileData, password);
            writeFile(outputFile, encrypted);
        } catch (Exception e) {
            throw new AppException("File encryption failed: " + e.getMessage(), e);
        }
    }

    @Override
    public void decryptFile(File inputFile, File outputFile, String password) throws Exception {
        try {
            byte[] encryptedData = readFile(inputFile);
            byte[] decrypted = decrypt(encryptedData, password);
            writeFile(outputFile, decrypted);
        } catch (Exception e) {
            throw new AppException("File decryption failed: " + e.getMessage(), e);
        }
    }

    private SecretKey generateKey(String password, byte[] salt) throws Exception {
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATION_COUNT, KEY_SIZE);
        SecretKey tmp = factory.generateSecret(spec);
        return new SecretKeySpec(tmp.getEncoded(), "AES");
    }

    private byte[] readFile(File file) throws IOException {
        try (FileInputStream fis = new FileInputStream(file);
             ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
            }
            return bos.toByteArray();
        }
    }

    private void writeFile(File file, byte[] data) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(data);
        }
    }
}