# Observer

## Lý thuyết
Định nghĩa quan hệ **một-nhiều**: khi một đối tượng (subject) thay đổi trạng thái, tất cả đối tượng phụ thuộc vào nó (observer) được **tự động thông báo** và cập nhật. Subject không cần biết observer cụ thể là loại gì, chỉ cần chúng implement chung interface.

## Cấu trúc
```
Observer (interface)     - update(temperature)
Subject (interface)      - registerObserver(o), removeObserver(o), notifyObservers()
WeatherStation             - ConcreteSubject; giu List<Observer>; setTemperature(t) doi state
                              roi tu goi notifyObservers() -> lap goi update() tren tung observer
PhoneDisplay, TvDisplay     - ConcreteObserver; nhan update(temperature) va tu quyet dinh hien thi the nao
```

## Ví dụ trong project
`MainTest.observerDemo()`:
```java
WeatherStation station = new WeatherStation();
station.registerObserver(new PhoneDisplay());
station.registerObserver(new TvDisplay());

station.setTemperature(30.5f);
// -> PhoneDisplay: temperature is now 30.5
// -> TvDisplay: temperature is now 30.5
```
`WeatherStation` không biết (và không cần biết) có bao nhiêu display, hay chúng hiển thị kiểu gì — chỉ cần gọi `notifyObservers()`. Thêm `WebDashboardDisplay` mới chỉ cần `register`, không sửa `WeatherStation`.

## Khi nào dùng
Cơ chế event/pub-sub, data binding UI, hệ thống thông báo (notification), reactive programming... Đây chính là nền tảng của nhiều framework UI (listener pattern) và message broker.
