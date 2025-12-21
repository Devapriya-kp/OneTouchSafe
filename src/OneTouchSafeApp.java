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
            System.out.println("2. Decrypt File");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter file path: ");
