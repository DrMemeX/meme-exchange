package ru.drmemex.memeexchange.dto.response.walletoperation;

import ru.drmemex.memeexchange.enums.WalletOperationDirection;
import ru.drmemex.memeexchange.enums.WalletOperationType;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record WalletOperationResponse(
        UUID id,
        WalletOperationType type,
        WalletOperationDirection direction,
        BigDecimal amount,
        UUID tradeId,
        UUID memeId,
        String memeTitle,
        UUID counterpartyId,
        String counterpartyLogin,
        UUID deletedAccountId,
        OffsetDateTime occurredAt
) {
}