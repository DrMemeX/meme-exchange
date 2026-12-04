package ru.drmemex.memeexchange.dto.response.user;

import java.time.OffsetDateTime;
import java.util.UUID;

import ru.drmemex.memeexchange.enums.UserRole;
import ru.drmemex.memeexchange.enums.UserStatus;

public record AdminUserResponse(
        UUID id,
        String login,
        UserRole role,
        UserStatus status,
        String blockReason,
        OffsetDateTime createdAt
) {
}