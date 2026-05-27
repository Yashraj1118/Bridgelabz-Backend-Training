package com.example.taskflow.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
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
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http) throws Exception {
        http
                .csrf(c -> c.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/public/**")
                        .permitAll()
                        .requestMatchers("/api/employees/**",
                                "/api/projects/**")
                        .hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/api/tasks/**")
                        .authenticated()
                        .requestMatchers("/api/reports/**")
                        .hasAnyRole("ADMIN", "MANAGER")
                        .anyRequest().authenticated()
                )
                .httpBasic(httpBasic ->
                        httpBasic.realmName("TaskFlow"));

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        var admin = User.withUsername("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN")
                .build();

        var manager = User.withUsername("manager")
                .password(passwordEncoder().encode("manager123"))
                .roles("MANAGER")
                .build();

        var employee = User.withUsername("employee")
                .password(passwordEncoder().encode("emp123"))
                .roles("EMPLOYEE")
                .build();

        return new InMemoryUserDetailsManager(
                admin, manager, employee);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}