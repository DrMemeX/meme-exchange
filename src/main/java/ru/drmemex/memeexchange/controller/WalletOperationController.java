package ru.drmemex.memeexchange.controller;

import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.drmemex.memeexchange.dto.response.common.ListResponse;
import ru.drmemex.memeexchange.dto.response.walletoperation.WalletOperationResponse;
import ru.drmemex.memeexchange.enums.WalletOperationType;

/**
 * API просмотра истории операций кошелька.
 */
@RequestMapping("/api/v1/wallets/me/operations")
public interface WalletOperationController {

    /**
     * Возвращает страницу операций собственного кошелька от новых к старым.
     * Для суперадминистратора возвращаются операции фонда площадки.
     *
     * @param type тип операции для фильтрации; {@code null} — все доступные типы
     * @param page номер страницы, начиная с нуля
     * @return страница операций кошелька
     */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    ListResponse<WalletOperationResponse> getOwnOperations(
            @RequestParam(name = "type", required = false)
            WalletOperationType type,

            @RequestParam(name = "page", defaultValue = "0")
            @Min(value = 0, message = "Номер страницы не может быть отрицательным")
            int page
    );
}