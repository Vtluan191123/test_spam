package vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.abstraction;

import vn.vtluan.test_spam_warehouse.design_pattern.structural.bridge.implementor.Color;

public class Circle extends Shape {
    public Circle(Color color) {
        super(color);
    }

    @Override
    public String draw() {
        return "Circle drawn in " + color.applyColor();
    }
}
