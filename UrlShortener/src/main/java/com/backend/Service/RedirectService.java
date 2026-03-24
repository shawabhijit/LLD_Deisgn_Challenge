package com.backend.Service;

import java.time.LocalDateTime;

public interface RedirectService {
    String getOriginalUrlFromShortUrl(String shortCode , String browser , String ipAddress , LocalDateTime clickAt);
}
