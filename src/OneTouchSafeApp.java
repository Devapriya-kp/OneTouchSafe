import java.util.Scanner;
import java.io.IOException;

public class OneTouchSafeApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FileManager fm = new FileManager();
        EncryptionService es = new EncryptionService();
        int choice;

        do {
            System.out.println("\n=== ONE TOUCH SAFE ===");
            System.out.println("1. Encrypt File");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter file path: ");
                    String path = sc.nextLine();

                    if (fm.fileExists(path)) {
                        try {
                            String content = fm.readFile(path);
                            String encrypted = es.encrypt(content);

                            String newPath = path + ".enc";
                            fm.writeFile(newPath, encrypted);

                            System.out.println("File encrypted successfully.");
                            System.out.println("Encrypted file: " + newPath);

                        } catch (IOException e) {
                            System.out.println("File error occurred.");
                        }
                    } else {
                        System.out.println("File does not exist.");
                    }
                    break;

                case 2:
                    System.out.println("Exiting One Touch Safe.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 2);

        sc.close();
    }
}
