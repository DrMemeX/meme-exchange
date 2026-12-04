package ru.drmemex.memeexchange.dto.response.meme;

import java.util.UUID;

public record PublishMemeResponse(
        UUID id,
        String title
) {
}