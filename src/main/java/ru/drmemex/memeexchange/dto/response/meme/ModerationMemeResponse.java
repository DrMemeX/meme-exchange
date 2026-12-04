package ru.drmemex.memeexchange.dto.response.meme;

import ru.drmemex.memeexchange.enums.MemeModerationStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record ModerationMemeResponse(
        UUID id,
        String title,
        String imageUrl,
        OffsetDateTime publishedAt,
        UUID ownerId,
        String ownerLogin,
        long viewsCount,
        long likesCount,
        BigDecimal currentValue,
        boolean forSale,
        MemeModerationStatus moderationStatus,
        String blockReason
) {
}