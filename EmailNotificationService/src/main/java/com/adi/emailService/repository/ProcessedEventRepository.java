package com.adi.emailService.repository;

import com.adi.emailService.entity.ProcessedEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProcessedEventRepository extends JpaRepository<ProcessedEvent,Long> {
    public Optional<ProcessedEvent> findByMessageId(String messageId);
}
