package org.igdevx.notification_service.controllers;

import org.igdevx.notification_service.models.Notification;
import org.igdevx.notification_service.repositories.NotificationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
class NotificationController {

    private final NotificationRepository repository;

    NotificationController(NotificationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    List<Notification> getNotifications(@RequestHeader("x-keycloak-id") String keycloakId) {
        return repository.findAllByUserId(keycloakId);
    }

    @PatchMapping("{notificationId}/read")
    void readNotification(@PathVariable Long notificationId,
                          @RequestHeader("x-keycloak-id") String keycloakId) {
        Notification n = repository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        if (!n.getUserId().equals(keycloakId)) {
            throw new RuntimeException("Unauthorized");
        }

        n.setRead(true);
        repository.save(n);
    }

    @PatchMapping("read-all")
    void readAllNotifications(@RequestHeader("x-keycloak-id") String keycloakId) {
        for (Notification n : repository.findAllByUserId(keycloakId)) {
            n.setRead(true);

            if (repository.save(n) == null) {
                throw new RuntimeException("Something went wrong");
            }
        }
    }

    @DeleteMapping("{notificationId}")
    void deleteNotification(@PathVariable Long notificationId,
                               @RequestHeader("x-keycloak-id") String keycloakId) {
        Notification n = repository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        if (!n.getUserId().equals(keycloakId)) {
            throw new RuntimeException("Unauthorized");
        }

        repository.delete(n);
    }
}
