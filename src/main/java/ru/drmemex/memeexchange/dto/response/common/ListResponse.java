package ru.drmemex.memeexchange.dto.response.common;

import java.util.List;

/**
 * Результат постраничной загрузки списка.
 *
 * @param <T> тип элементов списка
 * @param items элементы текущей страницы
 * @param page номер страницы
 * @param hasNext признак наличия следующей страницы
 */
public record ListResponse<T>(
        List<T> items,
        int page,
        boolean hasNext
) {
}