package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.state;

public class NewOrderState implements OrderState {
    @Override
    public OrderState next(OrderContext context) {
        return new ShippedOrderState();
    }

    @Override
    public String name() {
        return "NEW";
    }
}
