package ru.drmemex.memeexchange.dto.response.wallet;

import java.math.BigDecimal;
import java.util.UUID;

public record WalletResponse(
        UUID ownerId,
        BigDecimal balance
) {
}