package ru.drmemex.memeexchange.enums;

/**
 * Основание операции с мемкоинами в кошельке.
 */
public enum WalletOperationType {

    /** Пополнение кошелька. */
    TOP_UP,

    /** Покупка мема. */
    PURCHASE,

    /** Продажа мема. */
    SALE,

    /** Списание остатка баланса удаляемого аккаунта для перечисления в фонд площадки. */
    TRANSFER_TO_PLATFORM,

    /** Зачисление остатка баланса удаляемого аккаунта в фонд площадки. */
    PLATFORM_RECEIPT
}