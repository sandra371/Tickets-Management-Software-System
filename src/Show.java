import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class Show {
    private static int idCounter = 1;
    private int id;
    private String showName;
    private Date showDate;
    private List<Ticket> tickets;

    public Show(String showName, Date showDate) {
        this.id = idCounter++;
        this.showName = showName;
        this.showDate = showDate;
        this.tickets = new ArrayList<>();
    }

    public  int getIdCounter() {
        return this.idCounter;
    }

    public int getId() {
        return this.id;
    }

    public String getShowName() {
        return this.showName;
    }

    public Date getShowDate() {
        return this.showDate;
    }

    public List<Ticket> getTickets() {
        return this.tickets;
    }

    public void addTicket(Ticket ticket){
        tickets.add(ticket);
    }

    public void removeTicket(Ticket ticket){
        tickets.remove(ticket);
    }

    public int calculateRevenue() {
        int revenue = 0;
        for (Ticket t : tickets) {
            revenue += t.calculatePrice();
        }
        return revenue;
    }

}
