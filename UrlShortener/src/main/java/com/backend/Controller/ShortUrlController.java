package com.backend.Controller;

import com.backend.Request.CreateRequest;
import com.backend.Response.ShortUrlResponse;
import com.backend.Service.ShortUrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ShortUrlController {

    private final ShortUrlService shortUrlService;

    @PostMapping
    public ResponseEntity<ShortUrlResponse> generateShortUrl(@RequestBody CreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(shortUrlService.createShortUrl(request));
    }
}
