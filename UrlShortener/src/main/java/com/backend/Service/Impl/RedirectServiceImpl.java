package com.backend.Service.Impl;

import com.backend.Entity.ClickEvent;
import com.backend.Entity.ShortUrl;
import com.backend.Repository.ClickEventRepo;
import com.backend.Repository.ShortUrlRepo;
import com.backend.Service.RedirectService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RedirectServiceImpl implements RedirectService {

    private final ShortUrlRepo shortUrlRepo;
    private final ClickEventRepo clickEventRepo;
    private final RedisTemplate<String , String> redisTemplate;

    private static final String REDIS_KEY_PREFIX = "short:url:";

    @Override
    public String getOriginalUrlFromShortUrl(String shortCode,
                                             String browser,
                                             String ipAddress,
                                             LocalDateTime clickAt)
    {
        String key = REDIS_KEY_PREFIX + shortCode;
        String originalUrl = redisTemplate.opsForValue().get(key);

        if (originalUrl == null) {
            ShortUrl shortUrl = shortUrlRepo.findByShortCode(shortCode).orElseThrow(
                    () -> new RuntimeException("Could not find shortCode " + shortCode)
            );

            originalUrl = shortUrl.getOriginalUrl();

            redisTemplate.opsForValue().set(key, originalUrl);
        }


        ClickEvent event = ClickEvent.builder()
                .shortCode(shortCode)
                .browser(browser)
                .ipAddress(ipAddress)
                .clickAt(clickAt).build();

        clickEventRepo.save(event);

        return originalUrl;
    }
}
