
package com.example.application.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    // ユーザーID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ログインユーザー名
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    // 暗号化パスワード
    @Column(nullable = false, length = 255)
    private String password;

    // メールアドレス
    @Column(nullable = false, unique = true, length = 255)
    private String email;

    // 登録日時
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    // 更新日時
    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    // 論理削除フラグ（0：有効、1：削除）
    @Column(name = "deleted_flag", nullable = false)
    private Boolean deletedFlag = false;

    // 管理者権限フラグ（0：一般、1：管理者）
    @Column(name = "admin_flag", nullable = false)
    private Boolean adminFlag = false;

    // コンストラクタ
    public User() {
    }

    // Getter / Setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Boolean getDeletedFlag() {
        return deletedFlag;
    }

    public void setDeletedFlag(Boolean deletedFlag) {
        this.deletedFlag = deletedFlag;
    }

    public Boolean getAdminFlag() {
        return adminFlag;
    }

    public void setAdminFlag(Boolean adminFlag) {
        this.adminFlag = adminFlag;
    }
}
