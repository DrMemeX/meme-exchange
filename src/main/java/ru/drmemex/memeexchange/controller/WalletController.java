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

/**
 * API просмотра и учётного пополнения кошелька.
 */
@RequestMapping("/api/v1/wallets")
public interface WalletController {

    /**
     * Возвращает собственный кошелёк.
     * Для суперадминистратора возвращается кошелёк фонда площадки.
     *
     * @return сведения о владельце и балансе кошелька
     */
    @GetMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    WalletResponse getOwnWallet();

    /**
     * Выполняет пополнение собственного кошелька.
     * Повторный запрос с тем же идентификатором и данными
     * возвращает результат завершённого пополнения без повторного начисления.
     *
     * @param request данные для пополнения кошелька
     * @return результат пополнения и баланс после операции
     */
    @PostMapping("/me/top-up")
    @ResponseStatus(HttpStatus.OK)
    TopUpWalletResponse topUpOwnWallet(
            @Valid
            @RequestBody
            TopUpWalletRequest request
    );
}