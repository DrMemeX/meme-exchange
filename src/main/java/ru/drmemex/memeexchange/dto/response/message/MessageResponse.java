package ru.drmemex.memeexchange.dto.response.message;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Сведения о сообщении в личном диалоге.
 *
 * @param id идентификатор сообщения
 * @param conversationId идентификатор диалога
 * @param senderId идентификатор отправителя
 * @param senderLogin отображаемое имя отправителя
 * @param text текст сообщения
 * @param sentAt дата и время отправки
 */
public record MessageResponse(
        UUID id,
        UUID conversationId,
        UUID senderId,
        String senderLogin,
        String text,
        OffsetDateTime sentAt
) {
}