import java.util.Scanner;
import java.io.IOException;

public class OneTouchSafeApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FileManager fm = new FileManager();
        int choice;

        do {
            System.out.println("\n=== ONE TOUCH SAFE ===");
            System.out.println("1. Read File");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter file path: ");
                    String path = sc.nextLine();

                    if (fm.fileExists(path)) {
                        try {
                            String content = fm.readFile(path);
                            System.out.println("\n--- File Content ---");
                            System.out.println(content);
                        } catch (IOException e) {
                            System.out.println("Error reading the file.");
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
