package Payment;

public class Net_Banking extends Payment{
    public Net_Banking(String paymentId,double amount){
        super(paymentId,amount,PaymentMethod.UPI);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Net Banking Payment");
        status = PaymentStatus.SUCCESS;
    }
}

