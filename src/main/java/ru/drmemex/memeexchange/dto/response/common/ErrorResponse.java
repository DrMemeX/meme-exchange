package ru.drmemex.memeexchange.dto.response.common;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

public record ErrorResponse(
        OffsetDateTime timestamp,
        int status,
        String code,
        String message,
        String path,
        Map<String, List<String>> fieldErrors,
        Long retryAfterSeconds
) {
}