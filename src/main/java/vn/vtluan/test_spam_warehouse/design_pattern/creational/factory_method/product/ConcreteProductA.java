package vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.product;

public class ConcreteProductA implements Product {
    @Override
    public String produce() {
        return "Product A";
    }
}
