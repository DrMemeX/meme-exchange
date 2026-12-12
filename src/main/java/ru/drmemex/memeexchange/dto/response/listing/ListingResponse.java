package ru.drmemex.memeexchange.dto.response.listing;

import ru.drmemex.memeexchange.enums.ListingCloseReason;
import ru.drmemex.memeexchange.enums.ListingStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Сведения о предложении продажи мема.
 *
 * @param id идентификатор предложения
 * @param memeId идентификатор выставленного мема
 * @param memeTitle название мема
 * @param sellerId идентификатор продавца
 * @param sellerLogin отображаемое имя продавца
 * @param status состояние предложения
 * @param price цена в мемкоинах; после закрытия сохраняется последнее значение
 * @param createdAt дата и время создания предложения
 * @param closedAt дата и время закрытия; для активного предложения — {@code null}
 * @param closeReason причина закрытия; для активного предложения — {@code null}
 */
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