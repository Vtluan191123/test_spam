# Composite

## Lý thuyết
Tổ chức các đối tượng thành cấu trúc **cây phân cấp** (whole-part), cho phép client xử lý **đối tượng đơn lẻ (leaf)** và **nhóm đối tượng (composite)** một cách **đồng nhất** thông qua cùng một interface.

## Cấu trúc
```
FileSystemComponent (interface) - display(indent)
File   (leaf)      - khong co con, chi hien thi ten
Directory (composite) - chua List<FileSystemComponent> (co the la File hoac Directory khac),
                         display() de quy goi display() cua tung con
```

## Ví dụ trong project
`MainTest.compositeDemo()`:
```java
Directory root = new Directory("root");
Directory docs = new Directory("docs");
docs.add(new File("resume.pdf")).add(new File("cover_letter.docx"));
root.add(docs).add(new File("readme.md"));

System.out.println(root.display(""));
```
Output:
```
+ root
  + docs
    - resume.pdf
    - cover_letter.docx
  - readme.md
```
Client (`MainTest`) gọi `root.display("")` mà không cần biết bên trong là cây bao nhiêu tầng — `Directory` tự đệ quy gọi `display()` của từng con, dù con đó là `File` (leaf) hay `Directory` (composite) khác.

## Khi nào dùng
Khi dữ liệu có cấu trúc cây tự nhiên (hệ thống file, menu UI lồng nhau, cây tổ chức nhân sự, cây danh mục sản phẩm...) và bạn muốn thao tác (hiển thị, tính tổng, tìm kiếm...) thống nhất trên cả node lá lẫn node nhánh.
