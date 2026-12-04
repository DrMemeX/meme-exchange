package ru.drmemex.memeexchange.dto.request.user;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateAboutRequest(

        @NotNull(message = "Поле «О себе» обязательно")
        @Size(max = 500,
                message = "Текст «О себе» не должен превышать 500 символов")
        String about
) {
}