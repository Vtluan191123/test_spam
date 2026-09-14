# Facade

## Lý thuyết
Cung cấp một interface **đơn giản, thống nhất** cho một tập hợp các interface phức tạp bên trong một subsystem. Facade không thêm chức năng mới — nó chỉ **che đi độ phức tạp** (thứ tự gọi, số lượng lớp phải biết) để client dùng dễ hơn, đồng thời giảm sự phụ thuộc trực tiếp của client vào từng lớp con bên trong.

## Cấu trúc
```
subsystem/
  Amplifier, DvdPlayer, Projector    (class) - cac lop con doc lap, moi lop biet lam 1 viec cua minh
HomeTheaterFacade (class)                     - goi dung thu tu cac subsystem, expose 2 method don gian:
                                                 watchMovie(movie), endMovie()
```

## Ví dụ trong project
`MainTest.facadeDemo()`:
```java
HomeTheaterFacade homeTheater = new HomeTheaterFacade(new Amplifier(), new DvdPlayer(), new Projector());
homeTheater.watchMovie("Inception"); // ben trong: projector.on() -> amplifier.on() -> dvdPlayer.play(...)
homeTheater.endMovie();              // ben trong: dvdPlayer.stop() -> amplifier.off() -> projector.off()
```
Nếu không có Facade, client phải tự nhớ và gọi đúng thứ tự cả 3 subsystem mỗi lần muốn xem phim/dừng phim. Facade gói trình tự đó lại thành 1 lời gọi duy nhất.

## Lưu ý
Facade **không** ngăn client truy cập trực tiếp các subsystem nếu cần (client vẫn có thể `new Amplifier()` và gọi thẳng) — nó chỉ cung cấp một lối tắt cho trường hợp dùng phổ biến, giúp giảm coupling cho phần lớn client mà không giới hạn khả năng truy cập sâu khi thực sự cần.
