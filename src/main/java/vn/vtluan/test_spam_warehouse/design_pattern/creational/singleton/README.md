# Singleton

## Lý thuyết
Đảm bảo một class **chỉ có duy nhất một instance** trong toàn bộ ứng dụng, và cung cấp một điểm truy cập toàn cục (`getInstance()`) tới instance đó. Thường dùng cho: cấu hình ứng dụng, connection pool, cache, logger...

Cẩn thận: lạm dụng Singleton dễ biến nó thành "global state" ẩn, gây khó test (không thể mock/thay instance) và khó theo dõi ai đang sửa state dùng chung. Chỉ dùng khi thực sự chỉ cần 1 instance.

## Cấu trúc — Bill Pugh Singleton (holder class)
```java
public class AppConfig {
    private AppConfig() {}                 // constructor private, khong the new tu ben ngoai

    private static class Holder {          // class noi bo, chi duoc JVM nap khi lan dau
        static final AppConfig INSTANCE = new AppConfig();   // dung den (lazy)
    }

    public static AppConfig getInstance() {
        return Holder.INSTANCE;
    }
}
```
Cách này **lazy** (chỉ khởi tạo khi `getInstance()` được gọi lần đầu) và **thread-safe** mà không cần `synchronized`, vì cơ chế class-loading của JVM đã đảm bảo `Holder` chỉ được khởi tạo đúng 1 lần dù nhiều thread gọi đồng thời.

## Ví dụ trong project
`MainTest.singletonDemo()`:
```java
AppConfig config1 = AppConfig.getInstance();
AppConfig config2 = AppConfig.getInstance();

config1.setEnvironment("production");

System.out.println(config1 == config2);          // true - cung 1 instance
System.out.println(config2.getEnvironment());     // "production" - doi qua config1, thay qua config2
```

## Các cách hiện thực khác (không dùng ở đây)
- **Eager initialization**: khởi tạo `INSTANCE` ngay khi class load (`private static final AppConfig INSTANCE = new AppConfig();`) — đơn giản nhưng không lazy.
- **Double-checked locking**: dùng `volatile` + `synchronized` block kiểm tra 2 lần — lazy + thread-safe nhưng code rườm rà hơn Holder pattern.
- **Enum singleton**: `enum AppConfig { INSTANCE; }` — ngắn gọn nhất, tự động an toàn với serialization/reflection, nhưng không phù hợp nếu cần kế thừa class khác.
