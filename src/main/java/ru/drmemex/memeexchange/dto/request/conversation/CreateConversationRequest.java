package ru.drmemex.memeexchange.dto.request.conversation;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

/**
 * Запрос на создание личного диалога или получение существующего диалога с собеседником.
 *
 * @param recipientId идентификатор собеседника
 */
public record CreateConversationRequest(

        @NotNull(message = "Идентификатор собеседника обязателен")
        UUID recipientId
) {
}