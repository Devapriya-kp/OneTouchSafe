import java.util.Scanner;

public class OneTouchSafeApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== ONE TOUCH SAFE ===");
        System.out.println("1. Exit");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Exiting application.");
        }

        sc.close();
    }
}
