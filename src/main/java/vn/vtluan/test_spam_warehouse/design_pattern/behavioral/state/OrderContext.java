package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.state;

public class OrderContext {
    private OrderState state = new NewOrderState();

    public void advance() {
        state = state.next(this);
    }

    public String currentState() {
        return state.name();
    }
}
