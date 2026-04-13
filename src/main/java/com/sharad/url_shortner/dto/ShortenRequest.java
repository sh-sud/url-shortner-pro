package com.sharad.url_shortner.dto;

import jakarta.validation.constraints.NotNull;

public record ShortenRequest(
        @NotNull(message = "URL Cannot be empty")
        String longUrl,
        String customAlias
) {
}
