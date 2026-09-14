package vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.abstraction;

import vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.implementor.Color;

public class Square extends Shape {
    public Square(Color color) {
        super(color);
    }

    @Override
    public String draw() {
        return "Square drawn in " + color.applyColor();
    }
}
