package com.shaahil.resume.contact.repository;

import com.shaahil.resume.contact.entity.Outbox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OutboxRepository extends JpaRepository<Outbox, Long> {
    List<Outbox> findByPublished(Boolean published);
}
