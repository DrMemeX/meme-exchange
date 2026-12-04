package ru.drmemex.memeexchange.dto.response.user;

import java.time.OffsetDateTime;

public record LoginResponse(
        String accessToken,
        OffsetDateTime expiresAt
) {
}