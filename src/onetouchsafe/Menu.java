package onetouchsafe;

import java.util.Scanner;

public class Menu {

    private Encryptor encryptor = new Encryptor();
    private FileManager fm = new FileManager();
    private Scanner sc = new Scanner(System.in);

    public void showMainMenu() {

        System.out.println("=== One Touch Safe ===");
        System.out.println("1. Encrypt Folder");
        System.out.println("2. Decrypt Folder");
        System.out.println("3. Exit");
        System.out.print("Choose: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1 -> handleEncrypt();
            case 2 -> handleDecrypt();
            case 3 -> System.exit(0);
            default -> System.out.println("Invalid choice.");
        }
    }

    private void handleEncrypt() {
        System.out.print("Enter folder path: ");
        String path = sc.nextLine();

        if (fm.folderExists(path)) {
            encryptor.encryptFolder(path);
        } else {
            System.out.println("Folder not found.");
        }
    }

    private void handleDecrypt() {
        System.out.print("Enter folder path: ");
        String path = sc.nextLine();

        if (fm.folderExists(path)) {
            encryptor.decryptFolder(path);
        } else {
            System.out.println("Folder not found.");
        }
    }
}
