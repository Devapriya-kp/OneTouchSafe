import java.util.Scanner;

public class OneTouchSafeApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== ONE TOUCH SAFE ===");
            System.out.println("1. Encrypt File");
            System.out.println("2. Decrypt File");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Encryption module will be implemented.");
                    break;
                case 2:
                    System.out.println("Decryption module will be implemented.");
                    break;
                case 3:
                    System.out.println("Exiting One Touch Safe.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}
