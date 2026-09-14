package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.template_method;

public class JsonDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Reading data from JSON");
    }

    @Override
    protected void processData() {
        System.out.println("Parsing JSON fields");
    }

    @Override
    protected void writeData() {
        // Ghi de hook writeData() mac dinh, JSON can format rieng
        System.out.println("Writing processed data as JSON");
    }
}
