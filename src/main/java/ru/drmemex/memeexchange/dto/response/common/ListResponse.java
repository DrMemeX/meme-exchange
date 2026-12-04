package ru.drmemex.memeexchange.dto.response.common;

import java.util.List;

public record ListResponse<T>(
        List<T> items,
        int page,
        boolean hasNext
) {
}