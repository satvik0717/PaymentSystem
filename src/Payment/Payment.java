package Payment;


public abstract class Payment {
    protected String paymentId;
    protected double amount;
   protected PaymentMethod method;
   protected PaymentStatus status;

    public Payment(String paymentId, double amount,PaymentMethod method ) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.method = method;
        this.status = status;

    }
    public abstract void processPayment();

    public void displayDetails() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Amount: " + amount);
        System.out.println("Method: " + method);
        System.out.println("Status: " + status);

    }
}
