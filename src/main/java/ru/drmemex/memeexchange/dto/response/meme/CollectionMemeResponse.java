package ru.drmemex.memeexchange.dto.response.meme;

import ru.drmemex.memeexchange.enums.MemeModerationStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record CollectionMemeResponse(
        UUID id,
        String title,
        String imageUrl,
        BigDecimal currentValue,
        Boolean forSale,
        MemeModerationStatus moderationStatus,
        String blockReason
) {
}