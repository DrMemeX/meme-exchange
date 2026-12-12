package ru.drmemex.memeexchange.enums;

/**
 * Причина закрытия предложения о продаже мема.
 */
public enum ListingCloseReason {

    /** Успешная покупка мема. */
    PURCHASE,

    /** Снятие мема с продажи владельцем. */
    OWNER_WITHDRAWAL,

    /** Блокировка мема. */
    MEME_BLOCKED,

    /** Блокировка аккаунта продавца. */
    SELLER_BLOCKED,

    /** Удаление аккаунта продавца. */
    SELLER_DELETED
}