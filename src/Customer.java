public class Customer {
    private static int idCounter = 1 ;
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String deliveryAddress;
    private CustomerType customerType;
    private Double customerDiscount;
    private FoodVoucher foodVoucher;

    public Customer(String firstName, String lastName, String email, String deliveryAddress, CustomerType customerType, Double customerDiscount) {
        this.id = idCounter++;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.deliveryAddress = deliveryAddress;
        this.customerType = customerType;
        this.customerDiscount = customerDiscount;
    }

    public int getId() {
        return this.id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public String getDeliveryAddress() {
        return this.deliveryAddress;
    }

    public CustomerType getCustomerType() {
        return this.customerType;
    }

    public Double getCustomerDiscount() {
        return this.customerDiscount;
    }

    public void takeFoodVoucher(FoodVoucher voucher) {
        this.foodVoucher = voucher;
    }

    public void eatFood() {
        if (foodVoucher != null) {
            foodVoucher.eat();
        } else {
            System.out.println("No food voucher available.");
        }
    }
}

