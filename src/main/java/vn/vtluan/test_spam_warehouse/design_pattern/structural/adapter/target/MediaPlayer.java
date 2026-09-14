package vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.target;

// Interface ma client (AudioPlayer) mong muon lam viec cung
public interface MediaPlayer {
    void play(String audioType, String fileName);
}
