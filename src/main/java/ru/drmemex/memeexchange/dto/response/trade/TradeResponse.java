package ru.drmemex.memeexchange.dto.response.trade;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Сведения о завершённой сделке покупки мема.
 *
 * @param id идентификатор сделки
 * @param listingId идентификатор предложения, по которому выполнена покупка
 * @param memeId идентификатор купленного мема
 * @param memeTitle название купленного мема
 * @param sellerId идентификатор продавца
 * @param sellerLogin отображаемое имя продавца
 * @param buyerId идентификатор покупателя
 * @param buyerLogin отображаемое имя покупателя
 * @param amount сумма сделки в мемкоинах
 * @param completedAt дата и время завершения сделки
 */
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