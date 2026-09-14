package vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter;

import vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.adapter.MediaAdapter;
import vn.vtluan.test_spam_warehouse.design_pattern.structural.adapter.target.MediaPlayer;

// Client: chi ho tro mp3 sinh, cac dinh dang khac duoc uy quyen cho MediaAdapter
public class AudioPlayer implements MediaPlayer {
    @Override
    public void play(String audioType, String fileName) {
        if ("mp3".equalsIgnoreCase(audioType)) {
            System.out.println("Playing mp3 file: " + fileName);
        } else if ("vlc".equalsIgnoreCase(audioType) || "mp4".equalsIgnoreCase(audioType)) {
            MediaPlayer mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        } else {
            System.out.println("Invalid media type: " + audioType);
        }
    }
}
