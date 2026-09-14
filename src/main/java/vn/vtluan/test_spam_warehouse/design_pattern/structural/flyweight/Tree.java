package vn.vtluan.test_spam_warehouse.design_pattern.structural.flyweight;

// Context: chi giu du lieu ngoai lai (extrinsic) - toa do rieng cua tung cay - va tham chieu toi TreeType dung chung
public class Tree {
    private final int x;
    private final int y;
    private final TreeType type;

    public Tree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public String draw() {
        return type.draw(x, y);
    }
}
