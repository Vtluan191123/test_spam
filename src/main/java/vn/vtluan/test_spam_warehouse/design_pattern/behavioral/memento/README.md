# Memento

## Lý thuyết
Cho phép lưu lại (snapshot) trạng thái nội bộ của một đối tượng tại một thời điểm, để có thể **khôi phục (undo)** về trạng thái đó sau này — mà **không vi phạm encapsulation** (không để lộ chi tiết trạng thái ra ngoài object gốc).

## Cấu trúc
```
EditorMemento     - immutable; giu 1 ban "chup" content; constructor va getContent() package-private
                    -> chi TextEditor (cung package) doc/ghi duoc, ben ngoai (MainTest) chi cam duoc object,
                    khong doc duoc ben trong
TextEditor        - Originator; type(text) sua content; save() tao EditorMemento tu content hien tai;
                    restore(memento) gan lai content tu memento
History           - Caretaker; chi luu tru Deque<EditorMemento> (push/pop), KHONG doc noi dung ben trong,
                    chi chuyen tiep memento qua lai giua cac lan goi
```

## Ví dụ trong project
`MainTest.mementoDemo()`:
```java
TextEditor editor = new TextEditor();
History history = new History();

editor.type("Hello");
history.push(editor.save());  // luu snapshot "Hello"
editor.type(" World");        // content = "Hello World"

editor.restore(history.pop()); // phuc hoi ve snapshot da luu
// content tro lai "Hello"
```

## Khi nào dùng
Chức năng undo/redo (text editor, form nhập liệu nhiều bước, game save state...). Nếu trạng thái object rất lớn, cần cân nhắc chi phí bộ nhớ khi lưu nhiều memento (có thể áp dụng incremental/diff snapshot thay vì full copy).
