package ru.tasks.restapi.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import ru.tasks.restapi.data.Task;

import static ru.tasks.restapi.messaging.RabbitConfig.RABBIT_EXCHANGE;
import static ru.tasks.restapi.messaging.RabbitConfig.RABBIT_KEY;

@Component
public class Publisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    @Async
    public void publish(Task task) throws Exception {
        rabbitTemplate.convertAndSend(RABBIT_EXCHANGE, RABBIT_KEY, objectMapper.writeValueAsString(task));
    }
}