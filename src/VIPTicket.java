import java.util.Date;

public class VIPTicket extends Ticket {
    public VIPTicket(String showName, Date showDate, int rowNumber, int seatNumber, Customer ticketCustomer, int ticketPrice) {
        super(showName, showDate, rowNumber, seatNumber, ticketCustomer, ticketPrice);

        if (ticketCustomer.getCustomerType() != CustomerType.VIP) {
            throw new RuntimeException("Customer is not VIP");
        }

        calculatePrice();
    }

    @Override
    public int calculatePrice() {
        int total = getTicketPrice();
        if (getTicketCustomer().getCustomerDiscount() != null) {
            total -= (total * getTicketCustomer().getCustomerDiscount());
        }
        return total;
    }
}