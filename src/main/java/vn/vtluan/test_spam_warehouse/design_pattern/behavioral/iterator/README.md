# Iterator

## Lý thuyết
Cung cấp một cách để **duyệt tuần tự** các phần tử của một collection mà **không để lộ cấu trúc lưu trữ bên trong** (mảng, linked list, tree...) ra ngoài. Client chỉ biết `hasNext()`/`next()`, không biết/không quan tâm collection lưu dữ liệu bằng cấu trúc gì.

## Cấu trúc
```
NameIterator (interface)   - hasNext(), next()   [dat ten khac "Iterator" de tranh trung java.util.Iterator]
NameCollection              - Aggregate; chi expose createIterator(), giau mang String[] ben trong;
                              lop ArrayNameIterator (inner, private) implements NameIterator
```

## Ví dụ trong project
`MainTest.iteratorDemo()`:
```java
NameCollection collection = new NameCollection("Alice", "Bob", "Charlie");
NameIterator iterator = collection.createIterator();
while (iterator.hasNext()) {
    System.out.println("Name: " + iterator.next());
}
```
`MainTest` không biết `NameCollection` lưu dữ liệu bằng mảng — nếu sau này đổi sang `List` hay cấu trúc khác, code duyệt ở `MainTest` không cần sửa gì, miễn `createIterator()` vẫn trả về đúng `NameIterator`.

## Lưu ý
Đây là bản viết tay theo đúng GoF để hiểu cơ chế. Trong Java thực tế, nên cho collection `implements Iterable<T>` và dùng `java.util.Iterator<T>` có sẵn để tận dụng cú pháp for-each (`for (String name : collection)`) — pattern vẫn là Iterator, chỉ là dùng hạ tầng chuẩn của ngôn ngữ thay vì tự định nghĩa lại interface.
