package Payment;

public class CreditCard extends Payment{
    public CreditCard(String paymentId,double amount){
        super(paymentId,amount,PaymentMethod.CREDIT_CARD);
    }

    @Override
    public void processPayment() {
        System.out.println(" Processing Credit Card Payment");
        status = PaymentStatus.SUCCESS;
    }
}
