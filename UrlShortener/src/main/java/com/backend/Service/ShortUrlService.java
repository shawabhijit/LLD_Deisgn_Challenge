package com.backend.Service;

import com.backend.Request.CreateRequest;
import com.backend.Response.ShortUrlResponse;

public interface ShortUrlService {
    ShortUrlResponse createShortUrl(CreateRequest request);
    String generateShortUrl(String longUrl , String alias);
    void validateCustomAlias(String alias);
}
