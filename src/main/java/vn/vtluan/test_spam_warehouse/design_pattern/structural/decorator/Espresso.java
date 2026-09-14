package vn.vtluan.test_spam_warehouse.design_pattern.structural.decorator;

public class Espresso implements Beverage {
    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double cost() {
        return 25000;
    }
}
