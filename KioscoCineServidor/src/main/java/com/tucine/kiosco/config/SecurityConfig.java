package com.tucine.kiosco.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Indispensable para POST

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(authz -> authz
                        // --- REGLAS PÚBLICAS ---
                        // El uso de /** es VITAL. Sin él, las sub-rutas fallan.
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/peliculas/**").permitAll()
                        .requestMatchers("/api/funciones/**").permitAll()
                        .requestMatchers("/api/golosinas/**").permitAll()
                        .requestMatchers("/api/reservas/**").permitAll()
                        .requestMatchers("/api/salas/**").permitAll()
                        .requestMatchers("/api/tarifas/**").permitAll()
                        .requestMatchers("/api/reportes/**").permitAll()

                        // --- REGLA FINAL ---
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}