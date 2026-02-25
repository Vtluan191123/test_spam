package vn.vtluan.test_spam_warehouse.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitQueueConfig {

    public static final String QUEUE = "order.queue";
    public static final String EXCHANGE = "order.exchange";
    public static final String EXCHANGE_DLX = "order.dlx";
    public static final String ROUTING_KEY = "order.created";
    public static final String ROUTING_KEY_RETRY = "order.retry";

    @Bean
    public Queue queue() {
        return QueueBuilder.durable(QUEUE)
                .withArgument("x-dead-letter-exchange", EXCHANGE_DLX)       // đẩy sang DLX khi fail
                .withArgument("x-dead-letter-routing-key", ROUTING_KEY_RETRY)  // routing key đến retry queue
                .build();
    }

    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public Binding binding() {
        return BindingBuilder.bind(queue())
                .to(exchange())
                .with(ROUTING_KEY);
    }


}
