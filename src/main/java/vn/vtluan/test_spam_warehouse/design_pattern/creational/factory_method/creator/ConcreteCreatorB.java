package vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.creator;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.product.ConcreteProductB;
import vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.product.Product;

public class ConcreteCreatorB extends Creator {
    @Override
    protected Product createProduct() {
        return new ConcreteProductB();
    }
}
