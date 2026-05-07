package com.lld.models;

import java.util.UUID;
import com.lld.services.Notification;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class Subscriber {
    private String id;
    private String name;
    private String email;
    private SubscriberType subscriberType;
    private Notification notification;

    public Subscriber(String name, String email, SubscriberType type, NotificationType notificationType) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
        this.subscriberType = type;

        this.notification = NotificationFactory.getInstance(notificationType);
    }

    public void notify(String message) {
        notification.notifyMessage(message);
    }
}
