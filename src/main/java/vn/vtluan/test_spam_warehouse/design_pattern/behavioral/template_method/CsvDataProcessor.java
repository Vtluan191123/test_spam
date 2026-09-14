package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.template_method;

public class CsvDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Reading data from CSV");
    }

    @Override
    protected void processData() {
        System.out.println("Parsing CSV rows");
    }
}
