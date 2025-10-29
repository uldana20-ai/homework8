package adapter;

public class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Платёж выполнен через Stripe на сумму: " + totalAmount + " тг");
    }
}
