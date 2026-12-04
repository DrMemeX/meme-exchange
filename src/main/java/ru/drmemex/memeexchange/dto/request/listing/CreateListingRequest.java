package ru.drmemex.memeexchange.dto.request.listing;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateListingRequest(

        @NotNull(message = "Идентификатор мема обязателен")
        UUID memeId
) {
}