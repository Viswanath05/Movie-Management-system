package moviemanagement;

import java.util.Scanner;

public class MovieBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService();

        System.out.println("==== Welcome to Movie Ticket Booking System ====");
        System.out.println("Login as:\n1. Admin\n2. User\n3. Register as New User");
        System.out.print("Enter your choice: ");
        int option = sc.nextInt();
        sc.nextLine(); // consume newline

        boolean isAuthenticated = false;
        boolean isAdmin = false;

        switch (option) {
            case 1:
                AdminLogin adminLogin = new AdminLogin();
                isAuthenticated = adminLogin.login();
                isAdmin = true;
                break;
            case 2:
                UserLogin userLogin = new UserLogin();
                isAuthenticated = userLogin.login();
                break;
            case 3:
                new UserLogin().register();
                return;
            default:
                System.out.println("Invalid option.");
                return;
        }

        if (!isAuthenticated) {
            System.out.println("Login failed.");
            return;
        }

        int choice;
        do {
            System.out.println("\n===== Movie Ticket Booking System =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. View All Bookings");
            System.out.println("3. Search by Ticket ID");
            System.out.println("4. Highest Bill Booking");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    service.bookTicket();
                    break;
                case 2:
                    if (isAdmin) service.viewAll();
                    else System.out.println("Access denied: Admin only.");
                    break;
                case 3:
                    if (isAdmin) service.searchById();
                    else System.out.println("Access denied: Admin only.");
                    break;
                case 4:
                    if (isAdmin) service.highestBill();
                    else System.out.println("Access denied: Admin only.");
                    break;
                case 5:
                    service.cancelBooking();
                    break;
                case 6:
                    System.out.println("Thanks for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }
}