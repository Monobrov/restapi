package ru.tasks.restapi.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static ru.tasks.restapi.Utils.randomId;

@Configuration
public class RabbitConfig {

    public static final String RABBIT_EXCHANGE = "rexchange";
    public static final String RABBIT_QUEUE = "rqueue";
    public static final String RABBIT_KEY = randomId().toString();
    public static final String DLQ = "rdlq";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(RABBIT_EXCHANGE);
    }

    @Bean
    public Queue queue() {
        return QueueBuilder.durable(RABBIT_QUEUE)
                           .withArgument("x-dead-letter-exchange", "")
                           .withArgument("x-dead-letter-routing-key", DLQ)
                           .build();
    }

    @Bean
    public Queue dlq() {
        return QueueBuilder.durable(DLQ).ttl(3600000).build();
    }

    @Bean
    public Binding binding() {
        return BindingBuilder.bind(queue()).to(exchange()).with(RABBIT_KEY);
    }
}