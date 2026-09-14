package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.visitor;

// Them thao tac moi (vd: PriceVisitor, ExportVisitor) khong can sua Book/Fruit, chi them ConcreteVisitor
public interface ShopVisitor {
    void visit(Book book);
    void visit(Fruit fruit);
}
