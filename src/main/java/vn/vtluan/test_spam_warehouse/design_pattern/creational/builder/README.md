# Builder

## Lý thuyết
Tách quá trình **xây dựng** một đối tượng phức tạp ra khỏi **biểu diễn** của nó, để cùng một quá trình xây dựng có thể tạo ra nhiều biểu diễn khác nhau. Thường dùng khi đối tượng có nhiều thuộc tính (một số bắt buộc, một số tùy chọn) mà nếu dùng constructor nhiều tham số sẽ rất khó đọc/dễ nhầm thứ tự ("telescoping constructor").

## Cấu trúc
```
product/
  Computer              (class)     - san pham phuc tap, lap rap tung buoc bang setter
builder/
  ComputerBuilder        (interface) - khai bao cac buoc buildXxx(...) va getResult()
  GamingComputerBuilder   (class)     - 1 cach lap rap cu the
  OfficeComputerBuilder   (class)     - 1 cach lap rap khac (bo qua buildGpu)
director/
  ComputerDirector        (class)     - biet THU TU cac buoc lap rap can goi,
                                        khong biet CHI TIET tung buoc do Builder nao thuc hien
```

## Ví dụ trong project
`MainTest.builderDemo()`:
```java
ComputerDirector director = new ComputerDirector();

ComputerBuilder gamingBuilder = new GamingComputerBuilder();
director.constructGamingComputer(gamingBuilder); // director goi buildCpu/buildRam/... theo dung thu tu
Computer gaming = gamingBuilder.getResult();

ComputerBuilder officeBuilder = new OfficeComputerBuilder();
director.constructOfficeComputer(officeBuilder); // office builder bo qua buildGpu -> gpu = null
Computer office = officeBuilder.getResult();
```
`Director` tách biệt khỏi `Builder`: muốn đổi trình tự lắp ráp thì sửa `Director`, muốn đổi cách một bước cụ thể hoạt động thì sửa/thêm `Builder`.

## Lưu ý
Đây là **Builder cổ điển theo GoF** (có Director riêng). Trong Java hiện đại còn có kiểu "fluent builder" đơn giản hơn (builder lồng ngay trong class sản phẩm, không cần Director) — phù hợp khi chỉ cần 1 cách lắp ráp duy nhất.
