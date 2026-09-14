package vn.vtluan.test_spam_warehouse.design_pattern.creational.prototype;

public class Rectangle extends Shape {
    private int width;
    private int height;

    public Rectangle(int width, int height, String color) {
        this.width = width;
        this.height = height;
        this.color = color;
    }

    @Override
    public String draw() {
        return "Rectangle{width=" + width + ", height=" + height + ", color=" + color + "}";
    }
}
