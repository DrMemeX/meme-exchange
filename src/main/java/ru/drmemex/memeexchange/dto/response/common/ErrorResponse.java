package ru.drmemex.memeexchange.dto.response.common;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

/**
 * Ответ с описанием ошибки обработки запроса.
 *
 * @param timestamp дата и время формирования ответа
 * @param status HTTP-статус ответа
 * @param code машинный код ошибки
 * @param message описание ошибки
 * @param path путь запроса, при обработке которого возникла ошибка
 * @param fieldErrors ошибки проверки данных: имена полей и списки сообщений
 * @param retryAfterSeconds время ожидания до повторной попытки в секундах, если задано
 */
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