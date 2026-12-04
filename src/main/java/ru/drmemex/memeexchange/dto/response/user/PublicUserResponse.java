package ru.drmemex.memeexchange.dto.response.user;

import java.time.OffsetDateTime;
import java.util.UUID;

public record PublicUserResponse(
        UUID id,
        String login,
        String about,
        OffsetDateTime createdAt
) {
}