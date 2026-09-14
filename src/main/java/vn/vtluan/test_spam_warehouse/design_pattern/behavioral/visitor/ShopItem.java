package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.visitor;

// Element: chap nhan mot Visitor, "double dispatch" toi dung phuong thuc visit() ung voi kieu cu the
public interface ShopItem {
    void accept(ShopVisitor visitor);
}
