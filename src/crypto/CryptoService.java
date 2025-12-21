package crypto;

import java.io.File;

public interface CryptoService {
    byte[] encrypt(byte[] data, String password) throws Exception;
    byte[] decrypt(byte[] data, String password) throws Exception;
    void encryptFile(File inputFile, File outputFile, String password) throws Exception;
    void decryptFile(File inputFile, File outputFile, String password) throws Exception;
}