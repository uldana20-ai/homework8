package adapter;

public class PayPalPaymentProcessor implements IPaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Оплата через PayPal: " + amount + " тг");
    }
}
