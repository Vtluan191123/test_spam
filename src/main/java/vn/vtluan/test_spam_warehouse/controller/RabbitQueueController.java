package vn.vtluan.test_spam_warehouse.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.vtluan.test_spam_warehouse.service.producer.RabbitQueueProducer;

@RestController
@RequestMapping("api/")
public class RabbitQueueController {

    private final RabbitQueueProducer rabbitQueueProducer;

    public RabbitQueueController(RabbitQueueProducer rabbitQueueProducer) {
        this.rabbitQueueProducer = rabbitQueueProducer;
    }

    @PostMapping("rabbit/send_message")
    public void sendMessage(@RequestBody String message) {
        rabbitQueueProducer.sendMessage(message);
    }
}
