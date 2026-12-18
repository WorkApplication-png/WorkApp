
package com.example.application.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                // アクセス制御
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/register.html",
                                "/api/users")
                        .permitAll()
                        .anyRequest().authenticated())

                // ユーザー登録APIはログイン前でも利用可能にする
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/api/users"))

                // ログイン画面はSpring Securityの標準機能を使用
                .formLogin(Customizer.withDefaults());

        return http.build();
    }
}
