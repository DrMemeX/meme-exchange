package ru.drmemex.memeexchange.dto.response.trade;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record TradeResponse(
        UUID id,
        UUID listingId,
        UUID memeId,
        String memeTitle,
        UUID sellerId,
        String sellerLogin,
        UUID buyerId,
        String buyerLogin,
        BigDecimal amount,
        OffsetDateTime completedAt
) {
}