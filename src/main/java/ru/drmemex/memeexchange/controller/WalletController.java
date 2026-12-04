package ru.drmemex.memeexchange.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.drmemex.memeexchange.dto.request.wallet.TopUpWalletRequest;
import ru.drmemex.memeexchange.dto.response.wallet.TopUpWalletResponse;
import ru.drmemex.memeexchange.dto.response.wallet.WalletResponse;

@RequestMapping("/api/v1/wallets")
public interface WalletController {

    @GetMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    WalletResponse getOwnWallet();

    @PostMapping("/me/top-up")
    @ResponseStatus(HttpStatus.OK)
    TopUpWalletResponse topUpOwnWallet(
            @Valid
            @RequestBody
            TopUpWalletRequest request
    );
}