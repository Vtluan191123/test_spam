package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.command;

// Receiver: biet cach thuc hien hanh dong thuc su
public class Light {
    public void on() {
        System.out.println("Light is ON");
    }

    public void off() {
        System.out.println("Light is OFF");
    }
}
