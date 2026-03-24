package com.backend.Stretagy.ShortCodeStretagy;

import org.springframework.stereotype.Component;

@Component
public class CustomAliasStrategy implements ShortCodeGenerationStrategy {

    @Override
    public String generate(String alias) {
        return alias;
    }
}
