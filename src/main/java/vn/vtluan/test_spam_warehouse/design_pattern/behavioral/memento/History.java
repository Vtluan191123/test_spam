package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.memento;

import java.util.ArrayDeque;
import java.util.Deque;

// Caretaker: chi luu tru cac Memento (dang stack de undo), khong doc/sua noi dung ben trong
public class History {
    private final Deque<EditorMemento> undoStack = new ArrayDeque<>();

    public void push(EditorMemento memento) {
        undoStack.push(memento);
    }

    public EditorMemento pop() {
        return undoStack.pop();
    }
}
