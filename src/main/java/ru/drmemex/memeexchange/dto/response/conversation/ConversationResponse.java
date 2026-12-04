package ru.drmemex.memeexchange.dto.response.conversation;

import java.util.UUID;

public record ConversationResponse(
        UUID id,
        UUID interlocutorId,
        String interlocutorLogin
) {
}