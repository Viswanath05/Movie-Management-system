package moviemanagement;

import java.sql.*;
import java.util.Scanner;

public class UserLogin {
    public boolean login() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n==== User Login ====");
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try (Connection con = DBConfig.getConnection()) {
            PreparedStatement pst = con.prepareStatement("SELECT * FROM users WHERE email=? AND password=?");
            pst.setString(1, email);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            return false;
        }
    }

    public void register() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n==== User Registration ====");
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try (Connection con = DBConfig.getConnection()) {
            PreparedStatement pst = con.prepareStatement("INSERT INTO users (email, password) VALUES (?, ?)");
            pst.setString(1, email);
            pst.setString(2, password);
            pst.executeUpdate();
            System.out.println("Registration successful!");
        } catch (Exception e) {
            System.out.println("Registration error: " + e.getMessage());
        }
    }
}