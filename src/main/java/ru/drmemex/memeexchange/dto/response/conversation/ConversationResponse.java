package ru.drmemex.memeexchange.dto.response.conversation;

import java.util.UUID;

/**
 * Сведения о личном диалоге текущего пользователя.
 *
 * @param id идентификатор диалога
 * @param interlocutorId идентификатор собеседника
 * @param interlocutorLogin отображаемое имя собеседника
 */
public record ConversationResponse(
        UUID id,
        UUID interlocutorId,
        String interlocutorLogin
) {
}