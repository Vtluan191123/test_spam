package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;

// Invoker: chi biet goi command.execute(), khong biet Light hay cac receiver khac ben duoi
public class RemoteControl {
    private final Deque<Command> history = new ArrayDeque<>();

    public void pressButton(Command command) {
        command.execute();
        history.push(command);
    }
}
