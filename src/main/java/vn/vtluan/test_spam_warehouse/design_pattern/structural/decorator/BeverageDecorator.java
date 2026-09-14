package vn.vtluan.test_spam_warehouse.design_pattern.structural.decorator;

// Decorator boc mot Beverage khac va them hanh vi vao, ma van la mot Beverage
// -> co the chong nhieu lop decorator len nhau (Espresso + Milk + Sugar) thay vi to hop subclass
public abstract class BeverageDecorator implements Beverage {
    protected final Beverage beverage;

    protected BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }
}
