package com.backend.Stretagy.ShortCodeStretagy;

import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;

@Component
public class HashBasedStrategy implements ShortCodeGenerationStrategy {

    private static final String BASE62 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabhcdefghijklmnopqrstuvwxyz";

    @Override
    public String generate(String longUrl) {
        String hash = DigestUtils.md5DigestAsHex(longUrl.getBytes());
        String truncated = hash.substring(0, 12);
        long number = Long.parseLong(truncated , 16);
        return toBase62(number);
    }

    private String toBase62(long number) {
        StringBuilder sb = new StringBuilder();
        while(number > 0) {
            sb.append(BASE62.charAt((int) (number % 62)));
            number /= 62;
        }
        return sb.reverse().toString();
    }
}
