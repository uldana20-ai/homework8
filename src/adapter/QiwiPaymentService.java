package adapter;

public class QiwiPaymentService {
    public void pay(double sum) {
        System.out.println("Платёж через Qiwi успешно выполнен: " + sum + " тг");
    }
}
