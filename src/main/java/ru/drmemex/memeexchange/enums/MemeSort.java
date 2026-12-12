package ru.drmemex.memeexchange.enums;

/**
 * Порядок сортировки мемов в общей ленте.
 */
public enum MemeSort {

    /** По дате публикации от новых к старым. */
    NEWEST,

    /** По дате публикации от старых к новым. */
    OLDEST,

    /** По убыванию текущей оценки мема. */
    MOST_EXPENSIVE
}