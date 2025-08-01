package com.nb.repository;

import com.nb.modal.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface notificationRepository extends JpaRepository<Notification,Long> {

    List<Notification> findByUserId(Long userId);
    List<Notification> findBySalonId(Long salonId);
}
