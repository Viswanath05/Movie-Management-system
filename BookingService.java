package moviemanagement;

import java.sql.*;
import java.util.Scanner;

public class BookingService {
    Scanner sc = new Scanner(System.in);

    public void bookTicket() {
        try (Connection con = DBConfig.getConnection()) {
            System.out.print("Enter your name: ");
            String customerName = sc.nextLine();

            System.out.print("Enter movie name: ");
            String movieName = sc.nextLine();

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = sc.nextInt();
            sc.nextLine(); // consume leftover

            System.out.print("Enter price per ticket (₹60 or ₹190): ");
            int pricePerTicket = sc.nextInt();
            sc.nextLine(); // consume leftover

            if (pricePerTicket != 60 && pricePerTicket != 190) {
                System.out.println("Invalid ticket price.");
                return;
            }

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO bookings (customer_name, movie_name, number_of_tickets, price_per_ticket) VALUES (?, ?, ?, ?)"
            );
            pst.setString(1, customerName);
            pst.setString(2, movieName);
            pst.setInt(3, numberOfTickets);
            pst.setInt(4, pricePerTicket);

            pst.executeUpdate();
            System.out.println("Ticket booked successfully!");

        } catch (Exception e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    public void viewAll() {
        try (Connection con = DBConfig.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM bookings");

            while (rs.next()) {
                System.out.printf("ID: %d, Name: %s, Movie: %s, Tickets: %d, Price: %d, Total: %d\n",
                    rs.getInt("ticket_id"), rs.getString("customer_name"), rs.getString("movie_name"),
                    rs.getInt("number_of_tickets"), rs.getInt("price_per_ticket"),
                    rs.getInt("number_of_tickets") * rs.getInt("price_per_ticket"));
            }

        } catch (Exception e) {
            System.out.println("View failed: " + e.getMessage());
        }
    }

    public void searchById() {
        try (Connection con = DBConfig.getConnection()) {
            System.out.print("Enter ticket ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            PreparedStatement pst = con.prepareStatement("SELECT * FROM bookings WHERE ticket_id=?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                System.out.printf("Found -> ID: %d, Name: %s, Movie: %s, Tickets: %d, Price: %d, Total: %d\n",
                    rs.getInt("ticket_id"), rs.getString("customer_name"), rs.getString("movie_name"),
                    rs.getInt("number_of_tickets"), rs.getInt("price_per_ticket"),
                    rs.getInt("number_of_tickets") * rs.getInt("price_per_ticket"));
            } else {
                System.out.println("Ticket not found.");
            }

        } catch (Exception e) {
            System.out.println("Search failed: " + e.getMessage());
        }
    }

    public void highestBill() {
        try (Connection con = DBConfig.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT *, (number_of_tickets * price_per_ticket) AS total FROM bookings ORDER BY total DESC LIMIT 1"
            );

            if (rs.next()) {
                System.out.printf("Highest Bill -> ID: %d, Name: %s, Movie: %s, Total: %d\n",
                    rs.getInt("ticket_id"), rs.getString("customer_name"), rs.getString("movie_name"),
                    rs.getInt("total"));
            } else {
                System.out.println("No bookings found.");
            }

        } catch (Exception e) {
            System.out.println("Failed to find highest bill: " + e.getMessage());
        }
    }

    public void cancelBooking() {
        try (Connection con = DBConfig.getConnection()) {
            System.out.print("Enter ticket ID to cancel: ");
            int id = sc.nextInt();
            sc.nextLine();

            PreparedStatement pst = con.prepareStatement("DELETE FROM bookings WHERE ticket_id=?");
            pst.setInt(1, id);
            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("Booking canceled.");
            } else {
                System.out.println("Ticket ID not found.");
            }

        } catch (Exception e) {
            System.out.println("Cancel failed: " + e.getMessage());
        }
    }
}