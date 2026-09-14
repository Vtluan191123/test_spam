package vn.vtluan.test_spam_warehouse.design_pattern.structural.proxy;

// Virtual proxy: dai dien cho RealImage, chi tao RealImage (va chiu chi phi load) khi display() duoc goi lan dau
public class ProxyImage implements Image {
    private final String fileName;
    private RealImage realImage;

    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName);
        }
        realImage.display();
    }
}
