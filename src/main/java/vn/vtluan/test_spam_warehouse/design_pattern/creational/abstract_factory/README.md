# Abstract Factory

## Lý thuyết
Cung cấp một interface để tạo ra **cả một họ (family) các đối tượng liên quan** mà không cần chỉ rõ class cụ thể của chúng. Khác với Factory Method (1 phương thức tạo 1 sản phẩm), Abstract Factory có **nhiều phương thức tạo** trong cùng một factory, đảm bảo các sản phẩm tạo ra luôn **cùng một họ / đồng bộ với nhau**.

Vấn đề nó giải quyết: khi hệ thống có nhiều "biến thể" (theme, platform, region...) và mỗi biến thể cần một bộ sản phẩm đi cùng nhau — đổi factory là đổi nguyên cả bộ, không thể lẫn sản phẩm của biến thể này với biến thể khác.

## Cấu trúc
```
product/
  Button, Checkbox            (interface) - cac loai san pham trong 1 ho
  LightButton, LightCheckbox   (class)     - bien the "Light"
  DarkButton, DarkCheckbox     (class)     - bien the "Dark"
factory/
  GUIFactory                   (interface) - khai bao createButton(), createCheckbox()
  LightFactory, DarkFactory    (class)     - moi factory tao dung 1 bo Button+Checkbox cung theme
```

## Ví dụ trong project
`MainTest.abstractFactoryDemo()`:
```java
GUIFactory lightFactory = new LightFactory();
Button b = lightFactory.createButton();     // LightButton
Checkbox c = lightFactory.createCheckbox(); // LightCheckbox

GUIFactory darkFactory = new DarkFactory();
// darkFactory luon tra ve DarkButton + DarkCheckbox, khong bao gio lan voi Light*
```
Client chỉ làm việc với `GUIFactory`, `Button`, `Checkbox` (kiểu trừu tượng) — đổi `LightFactory` sang `DarkFactory` là đổi cả bộ giao diện mà không có rủi ro trộn lẫn `LightButton` với `DarkCheckbox`.

## So sánh nhanh với Factory Method
Xem [Factory Method](../factory_method/README.md). Abstract Factory thường được triển khai *bằng* nhiều Factory Method gộp lại trong 1 class factory.
