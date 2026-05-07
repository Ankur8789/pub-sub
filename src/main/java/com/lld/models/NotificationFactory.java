package com.lld.models;

import com.lld.services.Alert;
import com.lld.services.News;
import com.lld.services.Notification;

public class NotificationFactory {
    public static Notification getInstance(NotificationType type) {
        if (type.equals(NotificationType.ALERT))
            return new Alert();
        else
            return new News();
    }
}
