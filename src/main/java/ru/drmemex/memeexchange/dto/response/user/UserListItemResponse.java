package ru.drmemex.memeexchange.dto.response.user;

import java.time.OffsetDateTime;
import java.util.UUID;

public record UserListItemResponse(
        UUID id,
        String login,
        OffsetDateTime createdAt
) {
}