package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.memento;

// Originator: sinh ra Memento tu trang thai hien tai va co the phuc hoi lai tu mot Memento
public class TextEditor {
    private String content = "";

    public void type(String text) {
        content += text;
    }

    public String getContent() {
        return content;
    }

    public EditorMemento save() {
        return new EditorMemento(content);
    }

    public void restore(EditorMemento memento) {
        this.content = memento.getContent();
    }
}
