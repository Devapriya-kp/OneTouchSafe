package onetouchsafe;

import java.util.Scanner;

public class Menu {

    private final Scanner sc = new Scanner(System.in);

    public int showMainMenu() {
        System.out.println("=== One Touch Safe ===");
        System.out.println("1. Encrypt File");
        System.out.println("2. Decrypt File");
        System.out.println("3. Exit");
        System.out.print("Choose: ");

        return sc.nextInt();
    }

    public String askFilePath() {
        System.out.print("Enter file path: ");
        return sc.next();
    }

    public String askPassword() {
        System.out.print("Enter password (16 chars): ");
        return sc.next();
    }
}
