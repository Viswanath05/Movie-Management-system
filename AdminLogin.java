package moviemanagement;

import java.util.Scanner;

public class AdminLogin {
    private final String validUsername = "Viswa";
    private final String validPassword = "Viswa2315";

    public boolean login() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n==== Admin Login ====");
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (username.equals(validUsername) && password.equals(validPassword)) {
            System.out.println("Admin login successful!");
            return true;
        } else {
            System.out.println("Invalid admin credentials.");
            return false;
        }
    }

}
