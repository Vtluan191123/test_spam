package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.observer;

public class TvDisplay implements Observer {
    @Override
    public void update(float temperature) {
        System.out.println("TvDisplay: temperature is now " + temperature);
    }
}
