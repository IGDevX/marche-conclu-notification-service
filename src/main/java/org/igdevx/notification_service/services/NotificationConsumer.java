package org.igdevx.notification_service.services;

import org.igdevx.notification_service.events.NotificationEvent;
import org.igdevx.notification_service.models.Notification;
import org.igdevx.notification_service.repositories.NotificationRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    private final NotificationRepository repository;

    public NotificationConsumer(NotificationRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "${notification.topic}")
    public void consume(NotificationEvent event) {
        Notification notification = new Notification();
        notification.setUserId(event.userId());
        notification.setMessage(event.message());
        repository.save(notification);
    }
}
