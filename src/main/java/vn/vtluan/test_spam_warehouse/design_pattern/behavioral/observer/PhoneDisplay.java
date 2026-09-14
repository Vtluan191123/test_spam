package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.observer;

public class PhoneDisplay implements Observer {
    @Override
    public void update(float temperature) {
        System.out.println("PhoneDisplay: temperature is now " + temperature);
    }
}
