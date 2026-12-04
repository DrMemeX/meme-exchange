package ru.drmemex.memeexchange.dto.response.user;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record OwnProfileResponse(
        UUID id,
        String login,
        String email,
        String about,
        OffsetDateTime createdAt,
        BigDecimal balance
) {
}