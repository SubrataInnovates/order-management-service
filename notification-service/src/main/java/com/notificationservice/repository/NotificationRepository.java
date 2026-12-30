package com.notificationservice.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.notificationservice.entity.Notification;
import com.notificationservice.enums.NotificationStatus;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification,Long> {
    List<Notification> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<Notification> findByUserIdAndStatusOrderByCreatedAtDesc(Long userId, NotificationStatus status);
}
