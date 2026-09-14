package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.interpreter;

// Terminal expression: nut la cua cay cu phap, khong con chua expression con nao khac
public class NumberExpression implements Expression {
    private final int number;

    public NumberExpression(int number) {
        this.number = number;
    }

    @Override
    public int interpret() {
        return number;
    }
}
