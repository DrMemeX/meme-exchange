package ru.drmemex.memeexchange.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import ru.drmemex.memeexchange.dto.request.user.BlockUserRequest;
import ru.drmemex.memeexchange.dto.request.user.ChangeLoginRequest;
import ru.drmemex.memeexchange.dto.request.user.ChangePasswordRequest;
import ru.drmemex.memeexchange.dto.request.user.CreateAdminRequest;
import ru.drmemex.memeexchange.dto.request.user.DeleteAccountRequest;
import ru.drmemex.memeexchange.dto.request.user.LoginRequest;
import ru.drmemex.memeexchange.dto.request.user.UpdateAboutRequest;
import ru.drmemex.memeexchange.dto.response.user.AdminUserResponse;
import ru.drmemex.memeexchange.dto.response.user.LoginResponse;
import ru.drmemex.memeexchange.dto.response.user.OwnProfileResponse;
import ru.drmemex.memeexchange.dto.response.user.PublicUserResponse;
import ru.drmemex.memeexchange.dto.response.user.RegistrationResponse;
import ru.drmemex.memeexchange.dto.request.user.RegisterUserRequest;
import ru.drmemex.memeexchange.dto.response.user.UserListItemResponse;
import ru.drmemex.memeexchange.enums.UserRole;

import java.util.List;
import java.util.UUID;

/**
 * API регистрации, входа и управления аккаунтами.
 */
@RequestMapping("/api/v1/users")
public interface UserController {

    /**
     * Регистрирует новый аккаунт пользователя.
     *
     * @param request данные для регистрации
     * @return сведения о созданном аккаунте
     */
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    RegistrationResponse register(
            @Valid
            @RequestBody
            RegisterUserRequest request
    );

    /**
     * Выполняет вход в активный аккаунт.
     *
     * @param request данные для входа
     * @return токен доступа и срок его действия
     */
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    LoginResponse login(
            @Valid
            @RequestBody
            LoginRequest request
    );

    /**
     * Завершает текущий сеанс, сохраняя входы на других устройствах.
     */
    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void logout();

    /**
     * Возвращает собственный профиль текущего аккаунта.
     *
     * @return данные собственного профиля
     */
    @GetMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    OwnProfileResponse getOwnProfile();

    /**
     * Изменяет логин текущего аккаунта.
     *
     * @param request данные для смены логина
     */
    @PatchMapping("/me/login")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void changeLogin(
            @Valid
            @RequestBody
            ChangeLoginRequest request
    );

    /**
     * Изменяет пароль текущего аккаунта и завершает все его сеансы.
     *
     * @param request текущий и новый пароли
     */
    @PatchMapping("/me/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void changePassword(
            @Valid
            @RequestBody
            ChangePasswordRequest request
    );

    /**
     * Изменяет текст «О себе» в собственном профиле.
     *
     * @param request новый текст профиля
     */
    @PatchMapping("/me/about")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updateAbout(
            @Valid
            @RequestBody
            UpdateAboutRequest request
    );

    /**
     * Возвращает публичный профиль активного пользователя.
     *
     * @param userId идентификатор пользователя
     * @return данные публичного профиля
     */
    @GetMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    PublicUserResponse getPublicProfile(
            @PathVariable
            UUID userId
    );

    /**
     * Возвращает список активных пользователей с возможностью поиска по логину.
     *
     * @param login логин или его часть с учётом регистра; {@code null} — без поиска
     * @return список подходящих пользователей
     */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    List<UserListItemResponse> getUsers(
            @RequestParam(name = "login", required = false)
            String login
    );

    /**
     * Необратимо удаляет собственный аккаунт.
     *
     * @param request пароль и подтверждение удаления
     */
    @PostMapping("/me/deletion")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteOwnAccount(
            @Valid
            @RequestBody
            DeleteAccountRequest request
    );

    /**
     * Возвращает аккаунты, доступные для просмотра текущему администратору.
     *
     * @param login логин или его часть с учётом регистра; {@code null} — без поиска
     * @param role фильтр по роли; {@code null} — все доступные роли
     * @return список аккаунтов для администрирования
     */
    @GetMapping("/admin")
    @ResponseStatus(HttpStatus.OK)
    List<AdminUserResponse> getAccountsForAdministration(
            @RequestParam(name = "login", required = false)
            String login,

            @RequestParam(name = "role", required = false)
            UserRole role
    );

    /**
     * Создаёт отдельный аккаунт администратора.
     * Доступно только суперадминистратору.
     *
     * @param request данные создаваемого администратора
     * @return сведения о созданном аккаунте
     */
    @PostMapping("/admin/create")
    @ResponseStatus(HttpStatus.CREATED)
    AdminUserResponse createAdmin(
            @Valid
            @RequestBody
            CreateAdminRequest request
    );

    /**
     * Блокирует аккаунт в пределах полномочий текущего администратора.
     *
     * @param userId идентификатор блокируемого аккаунта
     * @param request причина блокировки
     */
    @PostMapping("/admin/{userId}/block")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void blockUser(
            @PathVariable
            UUID userId,

            @Valid
            @RequestBody
            BlockUserRequest request
    );

    /**
     * Разблокирует аккаунт в пределах полномочий текущего администратора.
     *
     * @param userId идентификатор разблокируемого аккаунта
     */
    @PostMapping("/admin/{userId}/unblock")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void unblockUser(
            @PathVariable
            UUID userId
    );
}
