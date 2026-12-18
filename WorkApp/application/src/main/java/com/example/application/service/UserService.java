
package com.example.application.service;

import com.example.application.entity.User;
import com.example.application.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ユーザー名で有効なユーザーを検索
    @Transactional(readOnly = true)
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsernameAndDeletedFlagFalse(username);
    }

    // メールアドレスで有効なユーザーを検索
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmailAndDeletedFlagFalse(email);
    }

    // ユーザー登録
    public User register(User user) {
        // パスワードをBCryptでハッシュ化
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 新規登録ユーザーは一般ユーザーとして登録
        user.setDeletedFlag(false);
        user.setAdminFlag(false);

        return userRepository.save(user);
    }

    // ユーザー情報更新
    public User update(User user) {
        return userRepository.save(user);
    }

    // 論理削除
    public void delete(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ユーザーが存在しません"));

        user.setDeletedFlag(true);
        userRepository.save(user);
    }
}
