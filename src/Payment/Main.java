package Payment;

public class Main {
    public static void main(String[] args) {
       Customer customer = new Customer("Bataman", "Bruce Wayne");
       Payment p1 = new CreditCard("abc101",10000.00);
       Payment p2 = new Upi("abc102",100000000.00);
       Payment p3 = new Net_Banking("abc103",20000.00);

        ;
        customer.createPayment(p1);
        customer.createPayment(p2);
        customer.createPayment(p3);

    }
}
