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

@RequestMapping("/api/v1/wallets/me/operations")
public interface WalletOperationController {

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