package ru.netology.daohibernate.Config;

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
@EnableMethodSecurity(
        securedEnabled = true,
        jsr250Enabled = true
)
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http
                .httpBasic(httpSecurityHttpBasicConfigurer -> {
                })
                .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry -> authorizationManagerRequestMatcherRegistry.requestMatchers("/persons/by-city/")
                        .permitAll()
                        .anyRequest()
                        .authenticated());
        return http.build();
    }


    @Bean
    public UserDetailsService userDetailsService() {
        var reader = User.builder()
                .username("Kirill")
                .password(passwordEncoder().encode("kirill"))
                .roles("READ")
                .build();
        var writer = User.builder()
                .username("Olya")
                .password(passwordEncoder().encode("olya"))
                .roles("WRITE")
                .build();
        var deleter = User.builder()
                .username("Oleg")
                .roles("DELETE")
                .password(passwordEncoder().encode("oleg"))
                .build();
        var admin = User.builder()
                .username("admin")
                .roles("READ", "WRITE", "DELETE")
                .password(passwordEncoder().encode("admin"))
                .build();

        return new InMemoryUserDetailsManager(reader,writer,deleter,admin);
    }
}
