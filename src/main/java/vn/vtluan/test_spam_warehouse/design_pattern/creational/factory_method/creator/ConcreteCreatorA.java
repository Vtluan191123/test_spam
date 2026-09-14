package vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.creator;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.product.ConcreteProductA;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.product.Product;

public class ConcreteCreatorA extends Creator {
    @Override
    protected Product createProduct() {
        return new ConcreteProductA();
    }
}
