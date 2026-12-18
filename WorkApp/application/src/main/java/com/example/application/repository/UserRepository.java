
package com.example.application.repository;

import com.example.application.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // 有効なユーザーをユーザー名で検索
    Optional<User> findByUsernameAndDeletedFlagFalse(String username);

    // 有効なユーザーをメールアドレスで検索
    Optional<User> findByEmailAndDeletedFlagFalse(String email);

}
