# Proxy

## Lý thuyết
Cung cấp một đối tượng **đại diện (proxy)** đứng trước một đối tượng thật (real subject), kiểm soát việc truy cập tới nó. Cả proxy và real subject cùng implement chung interface nên client dùng proxy y như dùng object thật, không biết có sự "chặn" ở giữa.

Vài biến thể phổ biến: **virtual proxy** (trì hoãn tạo object tốn kém tới khi thực sự cần — ví dụ dưới đây), **protection proxy** (kiểm tra quyền trước khi cho gọi), **remote proxy** (đại diện cho object ở máy khác), **caching proxy**.

## Cấu trúc
```
Image (interface)     - display()
RealImage (class)      - real subject; constructor da "load tu disk" ngay -> ton kem
ProxyImage (class)      - virtual proxy; giu fileName, CHUA tao RealImage ngay;
                          chi tao RealImage o lan display() dau tien, cac lan sau tai su dung
```

## Ví dụ trong project
`MainTest.proxyDemo()`:
```java
Image image = new ProxyImage("photo.jpg"); // chua load gi ca

image.display(); // lan dau: tao RealImage -> "Loading photo.jpg..." roi moi "Displaying photo.jpg"
image.display(); // lan sau: RealImage da co san -> chi "Displaying photo.jpg", KHONG load lai
```

## So sánh nhanh với Decorator
Cấu trúc code (một class bọc một class khác, cùng interface) khá giống Decorator, nhưng **mục đích khác nhau**: Decorator dùng để **thêm hành vi mới**; Proxy dùng để **kiểm soát truy cập** tới object đã có sẵn hành vi đó (client không hề biết/không cần biết có proxy ở giữa).
