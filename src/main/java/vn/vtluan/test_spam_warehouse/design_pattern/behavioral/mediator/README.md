# Mediator

## Lý thuyết
Tập trung logic giao tiếp giữa nhiều đối tượng ("colleague") vào **một đối tượng trung gian (mediator)**, thay vì để các đối tượng gọi trực tiếp lẫn nhau. Giảm số lượng liên kết chồng chéo (N đối tượng gọi thẳng nhau tạo ra tối đa N² liên kết) xuống còn mỗi colleague chỉ biết mediator.

## Cấu trúc
```
ChatMediator (interface)   - register(user), sendMessage(message, sender)
ChatRoomMediator            - ConcreteMediator; giu List<User>, khi sendMessage thi lap qua
                              tat ca user khac (tru sender) va goi user.receive(...)
User                        - Colleague; khong biet cac User khac ton tai, chi biet mediator;
                              send(msg) -> mediator.sendMessage(msg, this)
                              receive(msg, from) -> in ra tin nhan nhan duoc
```

## Ví dụ trong project
`MainTest.mediatorDemo()`:
```java
ChatMediator chatRoom = new ChatRoomMediator();
User alice = new User("Alice", chatRoom); // constructor tu goi mediator.register(this)
User bob = new User("Bob", chatRoom);

alice.send("Hi Bob!"); // -> "Bob received from Alice: Hi Bob!"
```
`alice` không hề giữ tham chiếu tới `bob`. Thêm `User` thứ 3 vào phòng chat không cần sửa `User` hay `Alice`/`Bob` — chỉ cần `register` vào `chatRoom`.

## So sánh nhanh với Observer
Cả hai đều giảm coupling trực tiếp giữa các object. Nhưng Mediator điều phối **giao tiếp hai chiều, nhiều-nhiều** qua một trung tâm; Observer là **một chiều, một-nhiều** (subject báo cho observer, observer không "trả lời" lại qua subject).
