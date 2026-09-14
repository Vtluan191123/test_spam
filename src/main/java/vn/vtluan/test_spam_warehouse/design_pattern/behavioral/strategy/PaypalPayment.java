package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.strategy;

public class PaypalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Paypal");
    }
}
