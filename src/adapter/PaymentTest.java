package adapter;

public class PaymentTest {
    public static void main(String[] args) {
        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(5000);

        IPaymentProcessor stripe = new StripePaymentAdapter(new StripePaymentService());
        stripe.processPayment(7500);

        IPaymentProcessor qiwi = new QiwiPaymentAdapter(new QiwiPaymentService());
        qiwi.processPayment(3200);
    }
}
