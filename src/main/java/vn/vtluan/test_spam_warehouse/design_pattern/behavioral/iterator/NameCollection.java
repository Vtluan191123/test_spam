package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.iterator;

// Aggregate: chi cong bo createIterator(), khong lo cau truc luu tru (mang) ra ngoai
public class NameCollection {
    private final String[] names;

    public NameCollection(String... names) {
        this.names = names;
    }

    public NameIterator createIterator() {
        return new ArrayNameIterator();
    }

    private class ArrayNameIterator implements NameIterator {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < names.length;
        }

        @Override
        public String next() {
            return names[index++];
        }
    }
}
