package vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.creator;

import vn.vtluan.test_spam_warehouse.design_pattern.creational.factory_method.product.Product;

public abstract class Creator {

    // Factory method: subclass quyet dinh tao Product cu the nao
    protected abstract Product createProduct();

    // Template method: dung factory method ma khong can biet class cu the cua Product
    public void produceProduct() {
        Product product = createProduct();
        System.out.println("Produced: " + product.produce());
    }
}
