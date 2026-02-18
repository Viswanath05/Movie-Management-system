package moviemanagement;

public class Booking {
    public int ticket_id;
    public String customer_name;
    public String movie_name;
    public int number_of_tickets;
    public int price_per_ticket;

    public Booking(int ticket_id, String customer_name, String movie_name, int number_of_tickets, int price_per_ticket) {
        this.ticket_id = ticket_id;
        this.customer_name = customer_name;
        this.movie_name = movie_name;
        this.number_of_tickets = number_of_tickets;
        this.price_per_ticket = price_per_ticket;
    }
}