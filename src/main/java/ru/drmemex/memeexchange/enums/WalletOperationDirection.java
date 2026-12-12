package ru.drmemex.memeexchange.enums;

/**
 * Направление изменения баланса кошелька.
 * Сумма операции хранится положительным числом.
 */
public enum WalletOperationDirection {

    /** Начисление мемкоинов на баланс кошелька. */
    CREDIT,

    /** Списание мемкоинов с баланса кошелька. */
    DEBIT
}