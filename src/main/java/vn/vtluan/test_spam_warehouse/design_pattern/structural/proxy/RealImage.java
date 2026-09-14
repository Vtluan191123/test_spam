package vn.vtluan.test_spam_warehouse.design_pattern.structural.proxy;

// Doi tuong that, viec khoi tao (loadFromDisk) rat ton kem nen khong nen goi som khi chua can
public class RealImage implements Image {
    private final String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Loading " + fileName + " from disk...");
    }

    @Override
    public void display() {
        System.out.println("Displaying " + fileName);
    }
}
