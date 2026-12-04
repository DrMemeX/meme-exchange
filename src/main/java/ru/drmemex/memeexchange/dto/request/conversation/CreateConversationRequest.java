package ru.drmemex.memeexchange.dto.request.conversation;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateConversationRequest(

        @NotNull(message = "Идентификатор собеседника обязателен")
        UUID recipientId
) {
}