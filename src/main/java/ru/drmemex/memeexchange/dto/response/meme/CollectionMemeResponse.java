package ru.drmemex.memeexchange.dto.response.meme;

import ru.drmemex.memeexchange.enums.MemeModerationStatus;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Сведения о меме в коллекции пользователя.
 *
 * @param id идентификатор мема
 * @param title название мема
 * @param imageUrl ссылка на изображение, если оно доступно для просмотра
 * @param currentValue текущая оценка мема в мемкоинах
 * @param forSale признак наличия активного предложения о продаже
 * @param moderationStatus состояние мема по результатам модерации
 * @param blockReason причина блокировки, если мем заблокирован
 */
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