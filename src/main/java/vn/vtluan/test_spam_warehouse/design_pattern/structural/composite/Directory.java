package vn.vtluan.test_spam_warehouse.design_pattern.structural.composite;

import java.util.ArrayList;
import java.util.List;

// Composite: chua danh sach cac FileSystemComponent con (co the la File hoac Directory khac)
public class Directory implements FileSystemComponent {
    private final String name;
    private final List<FileSystemComponent> children = new ArrayList<>();

    public Directory(String name) {
        this.name = name;
    }

    public Directory add(FileSystemComponent component) {
        children.add(component);
        return this;
    }

    @Override
    public String display(String indent) {
        StringBuilder sb = new StringBuilder(indent).append("+ ").append(name);
        for (FileSystemComponent child : children) {
            sb.append("\n").append(child.display(indent + "  "));
        }
        return sb.toString();
    }
}
