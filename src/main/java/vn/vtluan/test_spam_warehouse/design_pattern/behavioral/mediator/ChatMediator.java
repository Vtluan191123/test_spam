package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.mediator;

public interface ChatMediator {
    void register(User user);
    void sendMessage(String message, User sender);
}
