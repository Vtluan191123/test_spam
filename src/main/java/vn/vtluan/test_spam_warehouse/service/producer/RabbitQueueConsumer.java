package vn.vtluan.test_spam_warehouse.service.producer;

import com.rabbitmq.client.Channel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class RabbitQueueConsumer {

    Logger logger= LoggerFactory.getLogger(RabbitQueueConsumer.class);

    @RabbitListener( queues = "order.queue" ,ackMode = "MANUAL")
    public void receiveMessage(Message msg, Channel channel,@Payload String payload) throws IOException {
        logger.info("msg => {}",new String(msg.getBody(), StandardCharsets.UTF_8));
        logger.info("channel => {}",channel);
        logger.info("test => {}",payload);
        long tagDelivery = msg.getMessageProperties().getDeliveryTag();
        channel.basicAck(tagDelivery,false);
    }
}
