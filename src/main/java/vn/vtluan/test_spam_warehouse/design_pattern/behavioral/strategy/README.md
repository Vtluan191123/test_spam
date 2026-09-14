# Strategy

## Lý thuyết
Định nghĩa một họ thuật toán, đóng gói từng thuật toán vào một class riêng, để chúng **hoán đổi cho nhau tự do tại runtime**. Context không cài cứng logic thuật toán bên trong nó, mà ủy quyền cho một Strategy được gán vào.

## Cấu trúc
```
PaymentStrategy (interface)         - pay(amount)
CreditCardPayment, PaypalPayment      - ConcreteStrategy, moi class 1 cach thanh toan khac nhau
ShoppingCart (context)               - giu 1 PaymentStrategy hien tai (co the doi bang setPaymentStrategy);
                                        checkout(amount) chi goi paymentStrategy.pay(amount)
```

## Ví dụ trong project
`MainTest.strategyDemo()`:
```java
ShoppingCart cart = new ShoppingCart();
cart.setPaymentStrategy(new CreditCardPayment());
cart.checkout(100000); // "Paid 100000.0 via Credit Card"

cart.setPaymentStrategy(new PaypalPayment());
cart.checkout(50000);  // "Paid 50000.0 via Paypal"
```
`ShoppingCart.checkout()` không có `if (type == CREDIT_CARD) ... else if (type == PAYPAL) ...` — logic mỗi cách thanh toán nằm gọn trong class Strategy tương ứng. Thêm `MomoPayment` mới không cần sửa `ShoppingCart`.

## Khi nào dùng
Khi có nhiều biến thể của cùng một hành vi (thanh toán, sắp xếp, nén file, tính giá vận chuyển...) và muốn chọn/đổi biến thể linh hoạt mà không dùng nhiều nhánh điều kiện.
