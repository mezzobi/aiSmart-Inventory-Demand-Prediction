package com.aismart.repository;
import com.aismart.entity.Notification; import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationRepository extends JpaRepository<Notification,Long>{}
