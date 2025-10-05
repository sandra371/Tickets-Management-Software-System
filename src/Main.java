import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Customer c1 = new Customer("Sandra", "AbuAwad", "sandra@Gmail.com", "Buqata", CustomerType.REGULAR, null);
        Customer c2 = new Customer("Sara", "Aman", "sara@Gmail.com", "Tel Aviv", CustomerType.VIP, 0.1);


        AppleVoucher Apple = new AppleVoucher();
        BurgerVoucher burger = new BurgerVoucher();
        c2.takeFoodVoucher(Apple);

        System.out.println("Customer c2 eats food voucher:");
        c2.eatFood();
        System.out.println();

        Show show1 = new Show("Concert", new Date());
        Show show2 = new Show("Theater", new Date());

        RegularTicket t1 = new RegularTicket("Concert", new Date(), 1, 1, c1, 100);
        RegularTicket t2 = new RegularTicket("Concert", new Date(), 1, 2, c1, 120);
        VIPTicket t3 = new VIPTicket("Concert", new Date(), 1, 3, c2, 200);

        show1.addTicket(t1);
        show1.addTicket(t2);
        show1.addTicket(t3);

        show1.removeTicket(t2);

        int revenue = show1.calculateRevenue();
        System.out.println("Total revenue for " + show1.getShowName() + ": " + revenue);

        System.out.println("Ticket prices:");
        for (Ticket t : show1.getTickets()) {
            System.out.println("Ticket ID " + t.getId() + ": " + t.calculatePrice());
        }
    }
}