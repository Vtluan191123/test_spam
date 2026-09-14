package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.state;

public class DeliveredOrderState implements OrderState {
    @Override
    public OrderState next(OrderContext context) {
        // Trang thai cuoi cung, khong chuyen tiep nua
        return this;
    }

    @Override
    public String name() {
        return "DELIVERED";
    }
}
