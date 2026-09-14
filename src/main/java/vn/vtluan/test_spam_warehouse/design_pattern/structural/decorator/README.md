# Decorator

## Lý thuyết
Thêm hành vi/trách nhiệm mới cho một đối tượng **tại runtime** bằng cách **bọc (wrap)** nó trong một object decorator khác cùng implement chung interface — thay vì tạo subclass tĩnh cho từng tổ hợp tính năng. Có thể chồng nhiều lớp decorator lên nhau.

## Cấu trúc
```
Beverage (interface)          - getDescription(), cost()
Espresso (class)               - ConcreteComponent, san pham goc
BeverageDecorator (abstract)   - implements Beverage, boc mot Beverage khac ben trong (this.beverage)
MilkDecorator, SugarDecorator  - extends BeverageDecorator, moi decorator them mo ta + chi phi
                                  dua tren ket qua cua beverage ben trong roi cong them phan cua minh
```

## Ví dụ trong project
`MainTest.decoratorDemo()`:
```java
Beverage beverage = new SugarDecorator(new MilkDecorator(new Espresso()));
// getDescription(): "Espresso" + " + Milk" + " + Sugar"
// cost():           25000     +   5000     +   2000     = 32000
```
Mỗi lớp decorator gọi xuống `beverage` bên trong trước, rồi mới cộng thêm phần của mình — giống bóc từng lớp hành tây. Muốn có "Espresso + Sugar" (không Milk) chỉ cần đổi cách lồng: `new SugarDecorator(new Espresso())`, không cần tạo class `EspressoWithSugar` riêng.

## Khi nào dùng
Khi số tổ hợp tính năng lớn (VD: đồ uống × topping × size) mà tạo subclass cho từng tổ hợp sẽ bùng nổ số lượng class. Decorator cho phép kết hợp linh hoạt tại runtime thay vì cố định lúc biên dịch.

## So sánh nhanh với Bridge
Cả hai đều dùng composition thay vì kế thừa. Nhưng Bridge tách 2 **thứ nguyên biến đổi độc lập** (thường cố định sau khi tạo), còn Decorator **chồng nhiều lớp cùng loại interface** lên nhau để cộng dồn hành vi (linh hoạt thêm/bớt tại runtime).
