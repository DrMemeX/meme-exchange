package ru.drmemex.memeexchange.dto.response.message;

import java.time.OffsetDateTime;
import java.util.UUID;

public record MessageResponse(
        UUID id,
        UUID conversationId,
        UUID senderId,
        String senderLogin,
        String text,
        OffsetDateTime sentAt
) {
}