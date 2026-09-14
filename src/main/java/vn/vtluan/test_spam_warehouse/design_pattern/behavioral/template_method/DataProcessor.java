package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.template_method;

// Template method (final): co dinh bo khung thuat toan, cac buoc con duoc subclass tuy bien
public abstract class DataProcessor {

    public final void process() {
        readData();
        processData();
        writeData();
    }

    protected abstract void readData();
    protected abstract void processData();

    protected void writeData() {
        System.out.println("Writing processed data to default output");
    }
}
