# Template Method

## Lý thuyết
Định nghĩa **bộ khung (skeleton)** của một thuật toán trong một phương thức ở lớp cha (thường đánh dấu `final` để subclass không ghi đè được trình tự), còn **từng bước cụ thể** được để cho subclass tùy biến bằng cách override các phương thức trừu tượng (hoặc "hook" có sẵn cài đặt mặc định).

## Cấu trúc
```
DataProcessor (abstract)
  - process() [final]     : readData() -> processData() -> writeData()   <- KHONG the bi override thu tu
  - readData(), processData()  : abstract, subclass BAT BUOC cai dat
  - writeData()                : co cai dat mac dinh (hook), subclass duoc quyen ghi de neu can
CsvDataProcessor    - cai dat readData/processData cho CSV, dung writeData() mac dinh
JsonDataProcessor   - cai dat readData/processData cho JSON, VA ghi de ca writeData()
```

## Ví dụ trong project
`MainTest.templateMethodDemo()`:
```java
DataProcessor csvProcessor = new CsvDataProcessor();
csvProcessor.process();
// Reading data from CSV
// Parsing CSV rows
// Writing processed data to default output   <- dung hook mac dinh cua DataProcessor

DataProcessor jsonProcessor = new JsonDataProcessor();
jsonProcessor.process();
// Reading data from JSON
// Parsing JSON fields
// Writing processed data as JSON              <- da ghi de writeData()
```
Trình tự `readData -> processData -> writeData` được đảm bảo giống nhau ở MỌI subclass vì nằm trong `process()` (final) — subclass chỉ có thể thay đổi CÁCH từng bước hoạt động, không thể đổi THỨ TỰ các bước.

## So sánh nhanh với Strategy
Cả hai đều "tách phần thay đổi ra khỏi phần cố định". Nhưng Template Method dùng **kế thừa** (subclass override một phần thuật toán của lớp cha, chỉ 1 thuật toán tổng thể); Strategy dùng **composition** (Context giữ tham chiếu tới 1 object Strategy độc lập hoàn toàn, hoán đổi cả cục thuật toán chứ không phải từng bước).
