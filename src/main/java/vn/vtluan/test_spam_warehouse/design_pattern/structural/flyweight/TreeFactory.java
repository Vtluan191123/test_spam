package vn.vtluan.test_spam_warehouse.design_pattern.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

// Factory kiem soat viec chia se: cung name+color+texture thi tra ve lai cung mot TreeType da tao truoc do
public class TreeFactory {
    private static final Map<String, TreeType> TREE_TYPES = new HashMap<>();

    public static TreeType getTreeType(String name, String color, String texture) {
        String key = name + "-" + color + "-" + texture;
        return TREE_TYPES.computeIfAbsent(key, k -> new TreeType(name, color, texture));
    }

    public static int typeCount() {
        return TREE_TYPES.size();
    }
}
