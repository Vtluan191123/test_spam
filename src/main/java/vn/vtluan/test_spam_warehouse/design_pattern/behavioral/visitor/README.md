# Visitor

## Lý thuyết
Cho phép định nghĩa một **thao tác mới** áp dụng lên một nhóm class có sẵn (element hierarchy) **mà không cần sửa code của các class đó** — tách "cấu trúc dữ liệu" (Book, Fruit...) khỏi "thao tác xử lý trên dữ liệu" (tính giá, xuất file, kiểm tra hợp lệ...). Thêm thao tác mới = thêm 1 Visitor mới; thêm loại element mới = phải sửa mọi Visitor (đánh đổi ngược với Strategy/State).

Cơ chế: **double dispatch**. `element.accept(visitor)` gọi `visitor.visit(this)` — nhờ `this` có kiểu tĩnh cụ thể (`Book` hay `Fruit`) ngay tại nơi gọi, Java tự chọn đúng overload `visit(Book)` hay `visit(Fruit)` mà không cần if/instanceof.

## Cấu trúc
```
ShopItem (interface)        - accept(visitor)
Book, Fruit                  - ConcreteElement; accept() goi visitor.visit(this)
ShopVisitor (interface)      - overload: visit(Book), visit(Fruit)
PriceVisitor                 - ConcreteVisitor; cong don gia tri (total) qua tung lan visit()
```

## Ví dụ trong project
`MainTest.visitorDemo()`:
```java
List<ShopItem> items = List.of(
        new Book("Clean Code", 150000),
        new Fruit("Apple", 40000, 2));

PriceVisitor priceVisitor = new PriceVisitor();
for (ShopItem item : items) {
    item.accept(priceVisitor); // Book -> visit(Book); Fruit -> visit(Fruit)
}
priceVisitor.getTotal(); // 150000 + (40000 * 2) = 230000
```
Muốn thêm thao tác "xuất hóa đơn" (`InvoiceVisitor`) chỉ cần viết 1 class Visitor mới implement `ShopVisitor` — không đụng vào `Book`/`Fruit`.

## Khi nào dùng
Khi tập hợp các loại element **tương đối ổn định** (ít thêm loại mới) nhưng **các thao tác lên chúng thì hay thay đổi/thêm mới**. Nếu ngược lại (hay thêm element, thao tác cố định), Visitor sẽ gây khó bảo trì hơn là giúp ích.
