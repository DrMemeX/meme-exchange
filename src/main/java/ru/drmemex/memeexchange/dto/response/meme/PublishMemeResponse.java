package ru.drmemex.memeexchange.dto.response.meme;

import java.util.UUID;

/**
 * Результат успешной публикации мема.
 *
 * @param id идентификатор опубликованного мема
 * @param title название опубликованного мема
 */
public record PublishMemeResponse(
        UUID id,
        String title
) {
}