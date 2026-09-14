package vn.vtluan.test_spam_warehouse.design_pattern.creational.prototype;

public class Circle extends Shape {
    private int radius;

    public Circle(int radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    @Override
    public String draw() {
        return "Circle{radius=" + radius + ", color=" + color + "}";
    }
}
