package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.interpreter;

// Non-terminal expression: ket hop hai expression con, de quy goi interpret() cua tung ve
public class AddExpression implements Expression {
    private final Expression left;
    private final Expression right;

    public AddExpression(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() + right.interpret();
    }
}
