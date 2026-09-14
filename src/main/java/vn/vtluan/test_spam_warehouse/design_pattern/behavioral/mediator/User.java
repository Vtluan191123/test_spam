package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.mediator;

// Colleague: khong biet ve cac User khac, chi biet noi qua mediator
public class User {
    private final String name;
    private final ChatMediator mediator;

    public User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
        mediator.register(this);
    }

    public String getName() {
        return name;
    }

    public void send(String message) {
        mediator.sendMessage(message, this);
    }

    public void receive(String message, String fromUser) {
        System.out.println(name + " received from " + fromUser + ": " + message);
    }
}
