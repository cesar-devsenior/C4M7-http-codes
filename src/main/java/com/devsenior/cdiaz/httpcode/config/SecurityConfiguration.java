package com.devsenior.cdiaz.httpcode.config;

import java.lang.reflect.Method;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions(opt -> opt.sameOrigin()))
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/h2-console/**").permitAll()
                        .requestMatchers("/api/sample/**").permitAll()
                        .requestMatchers("/api/global/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/users/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/users/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers(HttpMethod.DELETE).hasRole("ADMIN")
                        .anyRequest().authenticated())
                .httpBasic(httpBasic -> {
                });

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // @Bean
    // public UserDetailsService userDetailsService() {
    //     var user = User.builder()
    //             .username("user")
    //             .password("$2a$12$eNq8R83TcAzPnQtEjjJiO.vd7gOjKWDfP9pZLBT/eFlhigfn3m0ii")
    //             .roles("USER")
    //             .build();

    //     var admin = User.builder()
    //             .username("admin")
    //             .password("$2a$12$dXpBryMBnDqbSeihYitvpOASobbxCW3BqJObdlIeRJhM5ZthUpdIW")
    //             .roles("USER", "ADMIN")
    //             .build();

    //     var guest = User.builder()
    //             .username("guest")
    //             .password("$2a$12$dXpBryMBnDqbSeihYitvpOASobbxCW3BqJObdlIeRJhM5ZthUpdIW")
    //             .roles("GUEST")
    //             .build();

    //     return new InMemoryUserDetailsManager(user, admin, guest);
    // }

}
