package ru.drmemex.memeexchange.dto.response.listing;

import ru.drmemex.memeexchange.enums.ListingCloseReason;
import ru.drmemex.memeexchange.enums.ListingStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record ListingResponse(
        UUID id,
        UUID memeId,
        String memeTitle,
        UUID sellerId,
        String sellerLogin,
        ListingStatus status,
        BigDecimal price,
        OffsetDateTime createdAt,
        OffsetDateTime closedAt,
        ListingCloseReason closeReason
) {
}