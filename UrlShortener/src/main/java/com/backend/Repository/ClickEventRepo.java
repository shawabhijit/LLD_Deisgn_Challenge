package com.backend.Repository;

import com.backend.Entity.ClickEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ClickEventRepo extends JpaRepository<ClickEvent , Long> {
    long countByShortCode(String shortCode);
    List<ClickEvent> findByShortCode(String shortCode);
    List<ClickEvent> findByShortCodeAndClickAtBetween(String shortCode, LocalDateTime start, LocalDateTime end);
}
