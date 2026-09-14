package vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.adaptee;

public class Mp4Player implements AdvancedMediaPlayer {
    @Override
    public void playVlc(String fileName) {
        // Mp4Player khong ho tro vlc
    }

    @Override
    public void playMp4(String fileName) {
        System.out.println("Playing mp4 file: " + fileName);
    }
}
