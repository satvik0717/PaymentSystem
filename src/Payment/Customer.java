package Payment;
public class Customer {
    private String customerId;
    private String customerName;

    public Customer(String customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public void createPayment(Payment payment) {

        System.out.println("\nCustomer : " + customerName);
        payment.processPayment();
        payment.displayDetails();
    }
}

