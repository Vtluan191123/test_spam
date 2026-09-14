# Prototype

## Lý thuyết
Tạo đối tượng mới bằng cách **sao chép (clone)** một đối tượng mẫu (prototype) có sẵn, thay vì khởi tạo lại từ đầu bằng `new` + gán từng field. Hữu ích khi việc khởi tạo tốn kém (nhiều bước cấu hình, đọc dữ liệu...) hoặc khi cần nhiều biến thể gần giống một object gốc.

## Cấu trúc
```
Shape (abstract, implements Cloneable)
  - field: color
  - abstract draw()
  - clone() : goi super.clone() (shallow copy) va ep kieu ve Shape
Circle extends Shape   (them field radius)
Rectangle extends Shape (them field width, height)
```

## Ví dụ trong project
`MainTest.prototypeDemo()`:
```java
Circle original = new Circle(10, "Red");
Circle copy = (Circle) original.clone(); // sao chep tu original, khong goi lai constructor moi voi tham so
copy.setColor("Blue");
copy.setRadius(20);

// original khong bi anh huong: Original{radius=10, color=Red}
// copy da doi:              Clone{radius=20, color=Blue}
```

## Lưu ý
`Object.clone()` mặc định là **shallow copy** (copy nguyên giá trị field, nếu field là reference thì bản sao và bản gốc trỏ chung 1 object con). Nếu `Shape` có field kiểu tham chiếu phức tạp (ví dụ `List`, object khác) cần **deep copy** thì phải tự override `clone()` để clone luôn cả field đó, tránh 2 object dùng chung 1 vùng nhớ ngoài ý muốn.
