package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.state;

// Moi state tu quyet dinh state ke tiep la gi, OrderContext khong can if/else theo trang thai
public interface OrderState {
    OrderState next(OrderContext context);
    String name();
}
