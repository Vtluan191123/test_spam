package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.visitor;

public class PriceVisitor implements ShopVisitor {
    private double total = 0;

    @Override
    public void visit(Book book) {
        total += book.getPrice();
    }

    @Override
    public void visit(Fruit fruit) {
        total += fruit.getPricePerKg() * fruit.getWeightKg();
    }

    public double getTotal() {
        return total;
    }
}
