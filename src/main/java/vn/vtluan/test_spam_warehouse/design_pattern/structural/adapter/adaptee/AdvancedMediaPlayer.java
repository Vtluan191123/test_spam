package vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.adaptee;

// Interface co san nhung khong tuong thich voi MediaPlayer (khac chu ky phuong thuc)
public interface AdvancedMediaPlayer {
    void playVlc(String fileName);
    void playMp4(String fileName);
}
