package vn.vtluan.test_spam_warehouse.design_pattern.structural.facade.subsystem;

public class DvdPlayer {
    public void play(String movie) {
        System.out.println("DvdPlayer playing \"" + movie + "\"");
    }

    public void stop() {
        System.out.println("DvdPlayer stopped");
    }
}
