package com.backend.Service.Impl;

import com.backend.Entity.ShortUrl;
import com.backend.Repository.ShortUrlRepo;
import com.backend.Request.CreateRequest;
import com.backend.Response.ShortUrlResponse;
import com.backend.Service.ShortUrlService;
import com.backend.Stretagy.ShortCodeStretagy.CustomAliasStrategy;
import com.backend.Stretagy.ShortCodeStretagy.HashBasedStrategy;
import com.backend.Stretagy.ShortCodeStretagy.ShortCodeGenerationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ShortUrlServiceImpl implements ShortUrlService {

    private final ShortUrlRepo shortUrlRepo;

    @Override
    public ShortUrlResponse createShortUrl(CreateRequest request) {
        if(request.getLongUrl() == null || request.getLongUrl().isEmpty()) {
            throw new IllegalArgumentException("LongUrl can not be empty.");
        }

        String shortCode = generateShortUrl(request.getLongUrl(), request.getAlias());

        ShortUrl url = ShortUrl.builder()
                .shortCode(shortCode)
                .originalUrl(request.getLongUrl())
                .createdAt(LocalDateTime.now())
                .expiredAt(LocalDateTime.now().plusDays(5))
                .build();

        url = shortUrlRepo.save(url);

        String shortUrl = "http://localhost:8081/"+shortCode;

        return ShortUrlResponse.builder()
                .shortUrl(shortUrl)
                .longUrl(request.getLongUrl())
                .createdAt(url.getCreatedAt())
                .expiredAt(url.getExpiredAt())
                .build();
    }

    @Override
    public String generateShortUrl(String longUrl, String alias) {
        ShortCodeGenerationStrategy strategy;
        if (alias != null && !alias.isEmpty()) {
            validateCustomAlias(alias);
            strategy = new CustomAliasStrategy();
            return strategy.generate(alias);
        }
        strategy = new HashBasedStrategy();
        return strategy.generate(longUrl);
    }

    @Override
    public void validateCustomAlias(String alias) {
        if(shortUrlRepo.existsByShortCode(alias)) {
            throw new IllegalArgumentException("Alias is already in use.");
        }

        if (!alias.matches("[a-z-A-Z0-9]{3,20}")){
            throw new IllegalArgumentException("Invalid short code.");
        }
    }
}
