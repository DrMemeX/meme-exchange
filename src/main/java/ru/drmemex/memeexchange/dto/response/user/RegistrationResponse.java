package ru.drmemex.memeexchange.dto.response.user;

import java.util.UUID;

public record RegistrationResponse(
        UUID id,
        String login
) {
}
