package ru.drmemex.memeexchange.dto.response.meme;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Сведения о меме для общей ленты и карточки мема.
 *
 * @param id идентификатор мема
 * @param title название мема
 * @param imageUrl ссылка на изображение
 * @param publishedAt дата и время публикации
 * @param ownerId идентификатор текущего владельца
 * @param ownerLogin логин текущего владельца или {@code Platform} для площадки
 * @param viewsCount количество уникальных просмотров
 * @param likesCount количество активных лайков
 * @param currentValue текущая оценка мема в мемкоинах
 * @param forSale признак наличия активного предложения о продаже
 */
public record MemeResponse(
        UUID id,
        String title,
        String imageUrl,
        OffsetDateTime publishedAt,
        UUID ownerId,
        String ownerLogin,
        long viewsCount,
        long likesCount,
        BigDecimal currentValue,
        boolean forSale
) {
}