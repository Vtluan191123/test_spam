# Flyweight

## Lý thuyết
Tiết kiệm bộ nhớ khi cần tạo **số lượng rất lớn** đối tượng tương tự nhau, bằng cách **chia sẻ (share)** phần dữ liệu giống nhau giữa các đối tượng thay vì mỗi object tự giữ một bản sao riêng.

Tách dữ liệu của object thành 2 phần:
- **Intrinsic** (nội tại): phần dùng chung, không đổi theo từng instance (VD: loại cây, màu, texture) → được cache và chia sẻ.
- **Extrinsic** (ngoại lai): phần riêng của từng instance (VD: tọa độ x, y) → client tự truyền vào khi cần, không lưu trong flyweight.

## Cấu trúc
```
TreeType (flyweight)   - name, color, texture (intrinsic, dung chung) + draw(x, y)
TreeFactory             - Map<key, TreeType> cache; getTreeType(name,color,texture) tra ve
                          lai instance cu neu da co, chi tao moi khi chua co
Tree (context)          - x, y (extrinsic, rieng tung cay) + tham chieu toi TreeType dung chung
```

## Ví dụ trong project
`MainTest.flyweightDemo()`:
```java
Tree t1 = new Tree(1, 1, TreeFactory.getTreeType("Oak", "Green", "Rough"));
Tree t2 = new Tree(2, 3, TreeFactory.getTreeType("Oak", "Green", "Rough")); // tra ve LAI cung TreeType voi t1
Tree t3 = new Tree(5, 5, TreeFactory.getTreeType("Pine", "DarkGreen", "Smooth"));

TreeFactory.typeCount(); // = 2, du co 3 Tree (t1 va t2 dung chung 1 TreeType "Oak")
```
Nếu một khu rừng có 1 triệu cây nhưng chỉ 5 loại cây khác nhau, ta chỉ cần 5 object `TreeType` được chia sẻ, thay vì 1 triệu bản sao dữ liệu `name/color/texture` giống hệt nhau.

## Khi nào dùng
Khi có rất nhiều object, phần lớn dữ liệu của chúng trùng lặp, và việc tách intrinsic/extrinsic là khả thi. Không nên dùng khi số lượng object nhỏ hoặc dữ liệu ít trùng lặp — độ phức tạp thêm vào (factory + tách state) không đáng.
