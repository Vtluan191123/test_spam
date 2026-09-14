package vn.vtluan.test_spam_warehouse.design_pattern.creational.abstract_factory.product;

public class LightCheckbox implements Checkbox {
    @Override
    public String paint() {
        return "Light Checkbox";
    }
}
