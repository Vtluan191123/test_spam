package vn.vtluan.test_spam_warehouse.design_pattern.structural.flyweight;

// Flyweight: du lieu noi tai (intrinsic) dung chung - name/color/texture - duoc chia se giua nhieu Tree
public class TreeType {
    private final String name;
    private final String color;
    private final String texture;

    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public String draw(int x, int y) {
        return name + "(" + color + ", " + texture + ") at [" + x + "," + y + "]";
    }
}
