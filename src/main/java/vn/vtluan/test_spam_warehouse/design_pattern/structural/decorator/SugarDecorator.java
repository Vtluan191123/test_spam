package vn.vtluan.test_spam_warehouse.design_pattern.structural.decorator;

public class SugarDecorator extends BeverageDecorator {
    public SugarDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " + Sugar";
    }

    @Override
    public double cost() {
        return beverage.cost() + 2000;
    }
}
