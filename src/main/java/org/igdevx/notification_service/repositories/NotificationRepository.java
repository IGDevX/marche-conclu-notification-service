package org.igdevx.notification_service.repositories;

import org.igdevx.notification_service.models.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findAllByUserId(String userId);
}
