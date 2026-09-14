package vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product;

public class LightButton implements Button {
    @Override
    public String paint() {
        return "Light Button";
    }
}
