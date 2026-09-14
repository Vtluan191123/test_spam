# Factory Method

## Lý thuyết
Định nghĩa một phương thức để tạo đối tượng, nhưng **để subclass quyết định class cụ thể nào sẽ được khởi tạo**. Client chỉ làm việc với kiểu trừu tượng (interface/abstract class), không phụ thuộc trực tiếp vào các lớp cụ thể.

Vấn đề nó giải quyết: nếu gọi `new ConcreteProduct()` rải rác khắp nơi, khi thêm loại sản phẩm mới phải sửa code ở nhiều chỗ. Factory Method gom việc tạo đối tượng vào một điểm (phương thức trừu tượng), tuân theo Open/Closed Principle — thêm loại mới chỉ cần thêm class, không sửa code cũ.

## Cấu trúc
```
product/
  Product              (interface)   - sản phẩm trừu tượng
  ConcreteProductA/B    (class)       - sản phẩm cụ thể
creator/
  Creator               (abstract)    - khai báo factory method createProduct() (abstract)
                                        và template method produceProduct() dùng nó
  ConcreteCreatorA/B     (class)       - override createProduct() để trả về ProductA/B
```

- `Creator.createProduct()` là **factory method**: mỗi subclass override để quyết định tạo `Product` nào.
- `Creator.produceProduct()` là template method: logic dùng chung, không cần biết `Product` cụ thể là gì.

## Ví dụ trong project
`MainTest.factoryMethodDemo()`:
```java
Creator creatorA = new ConcreteCreatorA();
creatorA.produceProduct(); // -> "Produced: Product A"

Creator creatorB = new ConcreteCreatorB();
creatorB.produceProduct(); // -> "Produced: Product B"
```
Client chỉ cầm biến kiểu `Creator`, không biết (và không cần biết) `ConcreteCreatorA`/`B` bên trong tạo ra `ConcreteProductA`/`B` như thế nào.

## So sánh nhanh với Abstract Factory
Factory Method chỉ có **1 phương thức tạo** cho **1 loại sản phẩm**. Nếu cần tạo **nhiều sản phẩm liên quan phải đồng bộ với nhau** (một họ sản phẩm), dùng [Abstract Factory](../abstract_factory/README.md) thay vì cố nhét nhiều factory method vào một Creator.
