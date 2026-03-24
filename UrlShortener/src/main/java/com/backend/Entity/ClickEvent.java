package com.backend.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "click_event")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClickEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String shortCode;
    private LocalDateTime clickAt;
    private String browser;
    private String ipAddress;
    private String country;

    @ManyToOne
    private ShortUrl shortUrl;
}
