package vn.vtluan.test_spam_warehouse.design_pattern.behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

// Mediator tap trung toan bo logic giao tiep, cac User khong goi truc tiep lan nhau
public class ChatRoomMediator implements ChatMediator {
    private final List<User> users = new ArrayList<>();

    @Override
    public void register(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(String message, User sender) {
        for (User user : users) {
            if (user != sender) {
                user.receive(message, sender.getName());
            }
        }
    }
}
