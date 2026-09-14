package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.memento;

// Memento: "chup" lai trang thai tai 1 thoi diem, immutable, chi TextEditor moi tao va doc duoc no
public class EditorMemento {
    private final String content;

    EditorMemento(String content) {
        this.content = content;
    }

    String getContent() {
        return content;
    }
}
