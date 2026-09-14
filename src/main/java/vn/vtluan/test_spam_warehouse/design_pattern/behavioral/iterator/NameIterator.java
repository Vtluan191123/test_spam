package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.iterator;

// Iterator: tach logic duyet phan tu ra khoi cau truc luu tru ben trong Aggregate
public interface NameIterator {
    boolean hasNext();
    String next();
}
