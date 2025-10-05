import java.util.Date;

public class RegularTicket extends Ticket {
    public RegularTicket(String showName, Date showDate, int rowNumber, int seatNumber, Customer ticketCustomer, int ticketPrice) {
        super(showName, showDate, rowNumber, seatNumber, ticketCustomer, ticketPrice);

        calculatePrice();
    }

}
