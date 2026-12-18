package com.example.application.controller;

import com.example.application.dto.UserRegisterRequest;
import com.example.application.entity.User;
import com.example.application.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ユーザー登録
    @PostMapping
    public ResponseEntity<Map<String, String>> register(
            @Valid @RequestBody UserRegisterRequest request) {

        // DTOからUser Entityへ変換
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());

        // ユーザー登録
        userService.register(user);

        // パスワードなどの内部情報はレスポンスに含めない
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("message", "ユーザー登録が完了しました"));
    }
}
