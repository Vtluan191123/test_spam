package vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.adaptee;

public class VlcPlayer implements AdvancedMediaPlayer {
    @Override
    public void playVlc(String fileName) {
        System.out.println("Playing vlc file: " + fileName);
    }

    @Override
    public void playMp4(String fileName) {
        // VlcPlayer khong ho tro mp4
    }
}
