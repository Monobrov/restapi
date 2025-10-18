package ru.tasks.restapi.messaging;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import ru.tasks.restapi.data.Task;

@Aspect
@Component
public class TaskEventAspect {

    @Autowired
    private Publisher publisher;

    @AfterReturning(value = "@annotation(event)", returning = "result")
    public void afterReturningCreated(JoinPoint jp, TaskEvent event, Object result) {
        if (!(result instanceof Task task)) {
            return;
        }

        Runnable action = () -> {
            try {
                publisher.publish(task);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };

        if (TransactionSynchronizationManager.isActualTransactionActive()) {
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    action.run();
                }
            });
        } else {
            action.run();
        }
    }
}
