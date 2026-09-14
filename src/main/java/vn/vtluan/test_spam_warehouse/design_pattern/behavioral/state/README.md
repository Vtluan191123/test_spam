# State

## Lý thuyết
Cho phép một đối tượng **thay đổi hành vi khi trạng thái nội tại của nó thay đổi** — nhìn như thể đối tượng đó đổi luôn cả class. Thay vì viết `if/else` hoặc `switch` theo trạng thái rải rác khắp nơi trong Context, mỗi trạng thái được tách thành một class riêng, tự biết trạng thái kế tiếp là gì.

## Cấu trúc
```
OrderState (interface)         - next(context): OrderState, name(): String
NewOrderState                    - next() -> ShippedOrderState
ShippedOrderState                 - next() -> DeliveredOrderState
DeliveredOrderState                - next() -> chinh no (trang thai cuoi, khong chuyen tiep nua)
OrderContext                     - giu 1 OrderState hien tai; advance() = state = state.next(this);
                                    currentState() tra ve ten trang thai hien tai
```

## Ví dụ trong project
`MainTest.stateDemo()`:
```java
OrderContext order = new OrderContext();
order.currentState(); // "NEW"
order.advance();
order.currentState(); // "SHIPPED"
order.advance();
order.currentState(); // "DELIVERED"
```
`OrderContext` không hề biết "sau SHIPPED thì tới DELIVERED" — logic chuyển trạng thái nằm trong chính từng `OrderState`. Thêm trạng thái mới (VD: `CancelledOrderState`) chỉ cần thêm class mới và sửa `next()` của state liên quan, không đụng vào `OrderContext`.

## So sánh nhanh với Strategy
Cấu trúc code gần như giống hệt nhau (Context giữ 1 interface, nhiều implementation). Khác nhau ở **ý định**: Strategy — các thuật toán **độc lập, client chủ động chọn** và không đổi qua lại lẫn nhau; State — các trạng thái **tự chuyển tiếp cho nhau** theo một vòng đời xác định, phản ánh máy trạng thái (state machine) của chính đối tượng.
