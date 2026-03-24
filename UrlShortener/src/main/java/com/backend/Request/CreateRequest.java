package com.backend.Request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateRequest {
    private String longUrl;
    private String alias;
}
