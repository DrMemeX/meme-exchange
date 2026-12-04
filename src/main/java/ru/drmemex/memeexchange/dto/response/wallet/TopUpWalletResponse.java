package ru.drmemex.memeexchange.dto.response.wallet;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record TopUpWalletResponse(
        UUID operationId,
        BigDecimal amount,
        BigDecimal balance,
        OffsetDateTime occurredAt
) {
}