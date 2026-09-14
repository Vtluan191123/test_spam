# Bridge

## Lý thuyết
Tách phần **abstraction** ("cái gì" — ví dụ Shape) khỏi phần **implementor** ("làm thế nào" — ví dụ Color), để cả hai có thể thay đổi/mở rộng **độc lập** với nhau mà không sinh ra bùng nổ tổ hợp subclass kiểu `RedCircle`, `BlueCircle`, `RedSquare`, `BlueSquare`, ...

Khác với kế thừa thông thường (Abstraction kế thừa trực tiếp), Bridge cho Abstraction **giữ một tham chiếu (has-a)** tới Implementor.

## Cấu trúc
```
implementor/
  Color                (interface) - applyColor()
  RedColor, BlueColor   (class)
abstraction/
  Shape                 (abstract)  - giu tham chieu Color, abstract draw()
  Circle, Square         (class)     - dung Color duoc truyen vao, khong quan tam Color nao
```

## Ví dụ trong project
`MainTest.bridgeDemo()`:
```java
Shape redCircle = new Circle(new RedColor());
Shape blueSquare = new Square(new BlueColor());

redCircle.draw();  // "Circle drawn in red"
blueSquare.draw(); // "Square drawn in blue"
```
Thêm `GreenColor` mới không cần sửa `Circle`/`Square`. Thêm `Triangle` mới không cần sửa `RedColor`/`BlueColor`. Số tổ hợp Shape × Color tăng tuyến tính (cộng) thay vì nhân (N×M subclass).

## So sánh nhanh với Adapter
Adapter dùng để **khớp một interface có sẵn không tương thích** (giải quyết vấn đề đã tồn tại). Bridge được **thiết kế từ đầu** để tách 2 chiều biến đổi độc lập (chủ động phòng tránh bùng nổ subclass).
