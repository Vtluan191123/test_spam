package vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.adapter;

import vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.adaptee.AdvancedMediaPlayer;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.adaptee.Mp4Player;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.adaptee.VlcPlayer;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.target.MediaPlayer;

// Chuyen doi loi goi tu MediaPlayer.play(...) sang dung phuong thuc tuong ung cua AdvancedMediaPlayer
public class MediaAdapter implements MediaPlayer {
    private final AdvancedMediaPlayer advancedMediaPlayer;

    public MediaAdapter(String audioType) {
        if ("vlc".equalsIgnoreCase(audioType)) {
            this.advancedMediaPlayer = new VlcPlayer();
        } else if ("mp4".equalsIgnoreCase(audioType)) {
            this.advancedMediaPlayer = new Mp4Player();
        } else {
            throw new IllegalArgumentException("Unsupported audio type: " + audioType);
        }
    }

    @Override
    public void play(String audioType, String fileName) {
        if ("vlc".equalsIgnoreCase(audioType)) {
            advancedMediaPlayer.playVlc(fileName);
        } else if ("mp4".equalsIgnoreCase(audioType)) {
            advancedMediaPlayer.playMp4(fileName);
        }
    }
}
