# Adapter

## Lý thuyết
Chuyển đổi interface của một class thành một interface khác mà client mong đợi, giúp các class có interface không tương thích có thể làm việc chung với nhau. Giống adapter cắm điện ngoài đời thực: không sửa được ổ cắm (target) hay thiết bị (adaptee), nên dùng một bộ chuyển đổi ở giữa.

## Cấu trúc
```
target/
  MediaPlayer            (interface) - interface client (AudioPlayer) mong muon: play(audioType, fileName)
adaptee/
  AdvancedMediaPlayer     (interface) - interface co san, KHAC chu ky voi MediaPlayer
  VlcPlayer, Mp4Player     (class)     - hien thuc AdvancedMediaPlayer
adapter/
  MediaAdapter            (class)     - implements MediaPlayer, ben trong boc mot AdvancedMediaPlayer
                                        va "dich" loi goi play(...) sang playVlc(...)/playMp4(...)
AudioPlayer (o goc package)            - client, implements MediaPlayer, tu xu ly mp3,
                                        con lai uy quyen cho MediaAdapter
```

## Ví dụ trong project
`MainTest.adapterDemo()`:
```java
AudioPlayer audioPlayer = new AudioPlayer();
audioPlayer.play("mp3", "song.mp3");   // AudioPlayer tu xu ly, khong can adapter
audioPlayer.play("mp4", "movie.mp4");  // -> tao MediaAdapter("mp4") -> goi Mp4Player.playMp4(...)
audioPlayer.play("vlc", "clip.vlc");   // -> tao MediaAdapter("vlc") -> goi VlcPlayer.playVlc(...)
```
`AudioPlayer` (client) không cần biết `VlcPlayer`/`Mp4Player` có chữ ký phương thức khác mình — `MediaAdapter` lo việc "dịch" đó.

## Khi nào dùng
Khi cần tích hợp một thư viện/API có sẵn (không sửa được source) vào hệ thống đang dùng một interface khác — thay vì sửa code cũ khắp nơi, viết 1 adapter ở ranh giới.
