import java.util.Date;

public class Ticket {
    private static int idCounter = 1;
    private int id;
    private String showName;
    private Date showDate;
    private int rowNumber;
    private int seatNumber;
    private Customer ticketCustomer;
    private int ticketPrice;

    public Ticket(String showName, Date showDate, int rowNumber, int seatNumber, Customer ticketCustomer, int ticketPrice) {
        this.id = idCounter++;
        this.showName = showName;
        this.showDate = showDate;
        this.rowNumber = rowNumber;
        this.seatNumber = seatNumber;
        this.ticketCustomer = ticketCustomer;
        this.ticketPrice = ticketPrice;

        calculatePrice();
    }

    public int getId() {return this.id;}

    public String getShowName() {
        return this.showName;
    }

    public Date getShowDate() {
        return this.showDate;
    }

    public int getRowNumber() {
        return this.rowNumber;
    }

    public int getSeatNumber() {
        return this.seatNumber;
    }

    public Customer getTicketCustomer() {
        return this.ticketCustomer;
    }

    public int getTicketPrice() {
        return this.ticketPrice;
    }


    public int calculatePrice(){
        return ticketPrice;
    }
}
