package ru.tasks.restapi.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.tasks.restapi.data.Notification;
import ru.tasks.restapi.data.Task;
import ru.tasks.restapi.service.NotificationService;

import static ru.tasks.restapi.Utils.randomId;
import static ru.tasks.restapi.messaging.RabbitConfig.DLQ;
import static ru.tasks.restapi.messaging.RabbitConfig.RABBIT_QUEUE;

@Component
public class Consumer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private ObjectMapper objectMapper;

    @RabbitListener(queues = RABBIT_QUEUE, concurrency = "8-10")
    public void receive(String payload) throws Exception {
        Task task = objectMapper.convertValue(objectMapper.readTree(payload), Task.class);
        Notification n = new Notification();
        n.setId(randomId());
        n.setUserId(task.getUserId());
        n.setMessage(task.getTitle());
        n.setNew(true);
        notificationService.save(n);
    }

    @RabbitListener(queues = DLQ)
    public void error(Message message) {
        rabbitTemplate.send(RABBIT_QUEUE, message.getMessageProperties().getReceivedRoutingKey(), message);
    }
}