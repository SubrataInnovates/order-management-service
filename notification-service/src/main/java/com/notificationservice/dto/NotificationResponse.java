package com.notificationservice.dto;



import java.time.LocalDateTime;

import com.notificationservice.enums.NotificationStatus;
import com.notificationservice.enums.NotificationType;

public record NotificationResponse(

        Long id,
        Long userId,
        String  title,
        String message,
        NotificationType type,
        NotificationStatus status,
        LocalDateTime createdAt,
        LocalDateTime readAt
) {
}
