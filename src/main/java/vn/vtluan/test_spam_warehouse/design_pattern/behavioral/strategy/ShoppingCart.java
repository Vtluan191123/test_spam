package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.strategy;

// Context: thay doi thuat toan (cach thanh toan) tai runtime bang cach doi Strategy, khong dong cung logic checkout
public class ShoppingCart {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(double amount) {
        paymentStrategy.pay(amount);
    }
}
