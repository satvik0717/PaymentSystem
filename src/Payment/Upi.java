package Payment;

public class Upi extends Payment{
    public Upi(String payemntId,double amount){
        super(payemntId,amount,PaymentMethod.UPI);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI Payment");
        status = PaymentStatus.SUCCESS;
    }
}
