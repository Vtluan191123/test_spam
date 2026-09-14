# Command

## Lý thuyết
Đóng gói một **request/hành động** thành một đối tượng, nhờ đó có thể tham số hóa client bằng các hành động khác nhau, xếp hàng đợi, ghi log, hoặc **hỗ trợ undo**. Tách rời "ai yêu cầu thực hiện" (Invoker) khỏi "ai thực sự biết làm" (Receiver).

## Cấu trúc
```
Command (interface)             - execute()
Light (receiver)                 - biet cach thuc hien that su: on(), off()
LightOnCommand, LightOffCommand   - ConcreteCommand, moi command giu 1 Receiver va goi dung method cua no
RemoteControl (invoker)          - chi biet goi command.execute(), khong biet Light ben duoi;
                                    co luu history (stack) de co the mo rong undo sau nay
```

## Ví dụ trong project
`MainTest.commandDemo()`:
```java
Light light = new Light();
RemoteControl remote = new RemoteControl();

remote.pressButton(new LightOnCommand(light));  // "Light is ON"
remote.pressButton(new LightOffCommand(light)); // "Light is OFF"
```
`RemoteControl` không có dòng code nào biết đến `Light` — nó chỉ gọi `command.execute()`. Muốn remote điều khiển thêm quạt, TV... chỉ cần thêm `Command` mới, không sửa `RemoteControl`.

## Khi nào dùng
Khi cần: hàng đợi lệnh (job queue), undo/redo, ghi log thao tác để replay, hoặc tách UI (nút bấm) khỏi logic nghiệp vụ thực thi phía sau.
