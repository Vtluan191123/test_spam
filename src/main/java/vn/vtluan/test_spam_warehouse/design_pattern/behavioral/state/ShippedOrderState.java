package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.state;

public class ShippedOrderState implements OrderState {
    @Override
    public OrderState next(OrderContext context) {
        return new DeliveredOrderState();
    }

    @Override
    public String name() {
        return "SHIPPED";
    }
}
