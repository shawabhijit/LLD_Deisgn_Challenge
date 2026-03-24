package com.backend.Controller;

import com.backend.Service.RedirectService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
public class RedirectController {

    private final RedirectService redirectService;

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToSameLongUrl(@PathVariable String shortCode , HttpServletRequest request) {
        String browser = request.getHeader("User-Agent");
        String ipAddress = request.getRemoteAddr();
        LocalDateTime clickAt = LocalDateTime.now();

        String longUrl = redirectService.getOriginalUrlFromShortUrl(
                shortCode,browser,ipAddress,clickAt
        );

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(longUrl))
                .build();
    }
}
