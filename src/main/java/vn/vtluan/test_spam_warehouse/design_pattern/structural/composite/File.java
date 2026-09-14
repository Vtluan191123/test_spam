package vn.vtluan.test_spam_warehouse.design_pattern.structural.composite;

// Leaf: khong co con
public class File implements FileSystemComponent {
    private final String name;

    public File(String name) {
        this.name = name;
    }

    @Override
    public String display(String indent) {
        return indent + "- " + name;
    }
}
