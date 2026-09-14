# Interpreter

## Lý thuyết
Định nghĩa cách biểu diễn ngữ pháp (grammar) của một ngôn ngữ đơn giản bằng các class, và dùng chúng để **diễn giải (interpret)** các câu thuộc ngôn ngữ đó. Mỗi loại "nút" trong ngữ pháp là một class Expression; một câu hợp lệ là một cây các Expression lồng nhau, diễn giải bằng cách đệ quy gọi `interpret()`.

## Cấu trúc
```
Expression (interface)          - interpret(): int
NumberExpression (terminal)      - nut la, tra ve gia tri so trong no
AddExpression (non-terminal)     - ket hop 2 Expression con: left.interpret() + right.interpret()
SubtractExpression (non-terminal) - tuong tu, phep tru
```

## Ví dụ trong project
`MainTest.interpreterDemo()` diễn giải biểu thức `5 + (10 - 3)`:
```java
Expression expression = new AddExpression(
        new NumberExpression(5),
        new SubtractExpression(new NumberExpression(10), new NumberExpression(3)));

expression.interpret(); // = 5 + (10 - 3) = 12
```
Cây biểu thức được dựng thủ công ở đây; trong ứng dụng thực tế thường có thêm một bộ **parser** đọc chuỗi (VD: `"5 + (10 - 3)"`) và tự dựng cây `Expression` tương ứng.

## Khi nào dùng
Chỉ phù hợp với ngữ pháp **đơn giản** (biểu thức toán học, quy tắc lọc, mẫu tìm kiếm nhỏ...). Ngữ pháp phức tạp nên dùng công cụ sinh parser chuyên dụng (ANTLR...) thay vì tự viết bằng tay theo pattern này, vì số lượng class sẽ tăng nhanh và khó bảo trì.
