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

@RequestMapping("/api/v1/users")
public interface UserController {

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    RegistrationResponse register(
            @Valid
            @RequestBody
            RegisterUserRequest request
    );

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    LoginResponse login(
            @Valid
            @RequestBody
            LoginRequest request
    );

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void logout();

    @GetMapping("/me")
    @ResponseStatus(HttpStatus.OK)
    OwnProfileResponse getOwnProfile();

    @PatchMapping("/me/login")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void changeLogin(
            @Valid
            @RequestBody
            ChangeLoginRequest request
    );

    @PatchMapping("/me/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void changePassword(
            @Valid
            @RequestBody
            ChangePasswordRequest request
    );

    @PatchMapping("/me/about")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updateAbout(
            @Valid
            @RequestBody
            UpdateAboutRequest request
    );

    @GetMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    PublicUserResponse getPublicProfile(
            @PathVariable
            UUID userId
    );

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    List<UserListItemResponse> getUsers(
            @RequestParam(name = "login", required = false)
            String login
    );

    @PostMapping("/me/deletion")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteOwnAccount(
            @Valid
            @RequestBody
            DeleteAccountRequest request
    );

    @GetMapping("/admin")
    @ResponseStatus(HttpStatus.OK)
    List<AdminUserResponse> getAccountsForAdministration(
            @RequestParam(name = "login", required = false)
            String login,

            @RequestParam(name = "role", required = false)
            UserRole role
    );

    @PostMapping("/admin/create")
    @ResponseStatus(HttpStatus.CREATED)
    AdminUserResponse createAdmin(
            @Valid
            @RequestBody
            CreateAdminRequest request
    );

    @PostMapping("/admin/{userId}/block")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void blockUser(
            @PathVariable
            UUID userId,

            @Valid
            @RequestBody
            BlockUserRequest request
    );

    @PostMapping("/admin/{userId}/unblock")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void unblockUser(
            @PathVariable
            UUID userId
    );
}
