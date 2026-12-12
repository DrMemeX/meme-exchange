package ru.drmemex.memeexchange.dto.request.listing;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

/**
 * Запрос на выставление собственного мема на продажу.
 *
 * @param memeId идентификатор выставляемого на продажу мема
 */
public record CreateListingRequest(

        @NotNull(message = "Идентификатор мема обязателен")
        UUID memeId
) {
}