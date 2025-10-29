package adapter;

public class QiwiPaymentAdapter implements IPaymentProcessor {
    private QiwiPaymentService qiwiService;

    public QiwiPaymentAdapter(QiwiPaymentService qiwiService) {
        this.qiwiService = qiwiService;
    }

    @Override
    public void processPayment(double amount) {
        qiwiService.pay(amount);
    }
}
