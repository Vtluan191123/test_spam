# Chain of Responsibility

## Lý thuyết
Cho một request đi qua một **chuỗi các handler**. Mỗi handler tự quyết định: tự xử lý request, hoặc đẩy tiếp cho handler kế tiếp trong chuỗi. Người gửi request không cần biết ai trong chuỗi sẽ xử lý nó.

## Cấu trúc
```
SupportHandler (abstract)   - giu tham chieu "next"; setNext(handler) tra ve next de chain duoc;
                               handle(level, issue): neu canHandle() thi tu xu ly,
                               khong thi day cho next.handle(...), het chuoi thi bao "khong ai xu ly duoc"
Level1/2/3Handler             - moi handler override canHandle(level) voi nguong khac nhau
```

## Ví dụ trong project
`MainTest.chainOfResponsibilityDemo()`:
```java
SupportHandler chain = new Level1Handler();
chain.setNext(new Level2Handler()).setNext(new Level3Handler());

chain.handle(1, "Forgot password");        // Level1Handler resolved
chain.handle(3, "Server outage");          // qua Level1 -> Level2 -> Level3Handler resolved
chain.handle(5, "Unknown critical issue"); // qua het chuoi, khong ai xu ly duoc
```
Muốn thêm `Level4Handler` chỉ cần nối thêm vào chuỗi, không phải sửa logic của các handler đã có.

## Khi nào dùng
Khi nhiều đối tượng có thể xử lý một request nhưng không biết trước chính xác ai sẽ xử lý (hệ thống approval nhiều cấp, middleware xử lý HTTP request, xử lý sự kiện UI theo cấp cha-con...).
