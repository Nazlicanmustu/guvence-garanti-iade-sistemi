package com.nazlicanmustu.guvence.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class GuvenlikAyarlari {

    @Bean
    public SecurityFilterChain guvenlik(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(izin -> izin
                        .requestMatchers("/kayit", "/giris").permitAll()
                        .requestMatchers("/firma/**").hasRole("FIRMA")
                        .requestMatchers("/urunler", "/talepler", "/talepler/**")
                        .hasRole("KULLANICI")
                        .anyRequest().authenticated()
                )
                .formLogin(giris -> giris
                        .loginPage("/giris")
                        .loginProcessingUrl("/giris")
                        .usernameParameter("kullaniciAdi")
                        .defaultSuccessUrl("/", true)
                        .permitAll()
                )
                .logout(cikis -> cikis
                        .logoutSuccessUrl("/giris?logout")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder sifreleme() {
        return new BCryptPasswordEncoder();
    }
}
