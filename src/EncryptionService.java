public class EncryptionService {

    private static final int SHIFT = 3;

    public String encrypt(String data) {
        StringBuilder encrypted = new StringBuilder();

        for (char ch : data.toCharArray()) {
            encrypted.append((char) (ch + SHIFT));
        }

        return encrypted.toString();
    }

    public String decrypt(String data) {
        StringBuilder decrypted = new StringBuilder();

        for (char ch : data.toCharArray()) {
            decrypted.append((char) (ch - SHIFT));
        }

        return decrypted.toString();
    }
}
