package vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.abstraction;

import vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.implementor.Color;

// Abstraction: giu tham chieu toi Implementor thay vi ke thua tu no
// -> so nhanh Shape x Color khong bung no theo kieu N*M subclass nhu ke thua thong thuong
public abstract class Shape {
    protected final Color color;

    protected Shape(Color color) {
        this.color = color;
    }

    public abstract String draw();
}
