package vn.vtluan.test_spam_warehouse.design_pattern.creational.prototype;

// Prototype: cho phep tao doi tuong moi bang cach "sao chep" mot instance co san thay vi khoi tao lai tu dau
public abstract class Shape implements Cloneable {
    protected String color;

    public void setColor(String color) {
        this.color = color;
    }

    public abstract String draw();

    @Override
    public Shape clone() {
        try {
            return (Shape) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
