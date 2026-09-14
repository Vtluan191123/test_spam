# Design Patterns

Tổng hợp 23 pattern GoF (Gang of Four), triển khai bằng ví dụ đơn giản để học, chia theo 3 nhóm chuẩn. Điểm vào chạy thử tất cả: `MainTest.java` (package `vn.vtluan.test_spam_warehouse`).

## 1. Creational — nhóm khởi tạo đối tượng
Giải quyet bài toán: **tạo đối tượng như thế nào** mà không lệ thuộc cứng vào `new` + tên class cụ thể.

| Package | Pattern | Ý tưởng cốt lõi |
|---|---|---|
| `creational/factory_method` | Factory Method | Subclass quyết định tạo loại sản phẩm nào |
| `creational/abstract_factory` | Abstract Factory | Một factory tạo ra cả **họ** sản phẩm liên quan, đồng bộ với nhau |
| `creational/builder` | Builder | Lắp ráp từng bước một đối tượng phức tạp |
| `creational/prototype` | Prototype | Tạo đối tượng mới bằng cách clone đối tượng có sẵn |
| `creational/singleton` | Singleton | Đảm bảo chỉ có duy nhất 1 instance trong toàn ứng dụng |

## 2. Structural — nhóm tổ chức cấu trúc
Giải quyết bài toán: **ghép các class/object lại với nhau** thành cấu trúc lớn hơn mà vẫn linh hoạt.

| Package | Pattern | Ý tưởng cốt lõi |
|---|---|---|
| `structural/adapter` | Adapter | Chuyển đổi interface không tương thích thành interface client cần |
| `structural/bridge` | Bridge | Tách "cái gì" (abstraction) khỏi "làm thế nào" (implementor) |
| `structural/composite` | Composite | Xử lý đồng nhất object đơn lẻ và cây object (whole-part) |
| `structural/decorator` | Decorator | Thêm hành vi cho object bằng cách bọc (wrap), không cần subclass |
| `structural/facade` | Facade | Cổng vào đơn giản che đi một hệ thống con phức tạp |
| `structural/flyweight` | Flyweight | Chia sẻ dữ liệu chung để tiết kiệm bộ nhớ khi có rất nhiều object |
| `structural/proxy` | Proxy | Đại diện kiểm soát truy cập tới một object thật (lazy load, cache, quyền...) |

## 3. Behavioral — nhóm hành vi / giao tiếp giữa các object
Giải quyết bài toán: **các object giao tiếp và phân chia trách nhiệm** với nhau như thế nào.

| Package | Pattern | Ý tưởng cốt lõi |
|---|---|---|
| `behavioral/chain_of_responsibility` | Chain of Responsibility | Chuyển request qua một chuỗi handler cho tới khi có ai xử lý |
| `behavioral/command` | Command | Đóng gói một request/hành động thành object |
| `behavioral/interpreter` | Interpreter | Biểu diễn ngữ pháp và diễn giải câu theo ngữ pháp đó |
| `behavioral/iterator` | Iterator | Duyệt phần tử của collection mà không lộ cấu trúc lưu trữ bên trong |
| `behavioral/mediator` | Mediator | Tập trung logic giao tiếp giữa nhiều object vào 1 nơi |
| `behavioral/memento` | Memento | Lưu và khôi phục trạng thái trước đó của object (undo) |
| `behavioral/observer` | Observer | Một-nhiều: khi subject đổi trạng thái, mọi observer được báo |
| `behavioral/state` | State | Hành vi object thay đổi theo trạng thái nội tại của nó |
| `behavioral/strategy` | Strategy | Chọn thuật toán tại runtime, hoán đổi cho nhau tự do |
| `behavioral/template_method` | Template Method | Định nghĩa khung thuật toán, để subclass tùy biến từng bước |
| `behavioral/visitor` | Visitor | Thêm thao tác mới lên một nhóm class mà không sửa các class đó |

Mỗi package con có file `README.md` riêng mô tả: lý thuyết, cấu trúc (vai trò các class), và ví dụ cụ thể đang triển khai trong package đó.
