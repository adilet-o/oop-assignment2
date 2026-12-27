public class Ticket {

    private static int nextId = 1;

    private final int id;
    private double price;
    private boolean isBooked;
    private String dateTime;
    private final Seat seat;
    private Customer customer;

    public Ticket(double price, String dateTime, int row, int seatNumber, Customer customer) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.id = nextId++;
        this.price = price;
        this.dateTime = dateTime;
        this.seat = new Seat(row, seatNumber);
        this.customer = customer;
        this.isBooked = false;
    }

    public void book() {
        isBooked = true;
    }

    public void cancel() {
        isBooked = false;
    }

    public double calculatePrice() {
        return price;
    }

    public int getId() { return id; }
    public boolean isBooked() { return isBooked; }
    public String getDateTime() { return dateTime; }
    public Seat getSeat() { return seat; }
    public Customer getCustomer() { return customer; }

    @Override
    public String toString() {
        return "Ticket #" + id + ", " + dateTime + ", price: " + calculatePrice()
                + ", booked: " + isBooked;
    }
}
