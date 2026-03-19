package com.example.lab1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder(); // [cite: 27]
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder pe) {
        String password = pe.encode("123"); // [cite: 34]
        // Khởi tạo 3 user theo yêu cầu [cite: 29, 30, 31]
        UserDetails user1 = User.withUsername("user@gmail.com").password(password).roles("USER").build();
        UserDetails user2 = User.withUsername("admin@gmail.com").password(password).roles("ADMIN").build();
        UserDetails user3 = User.withUsername("both@gmail.com").password(password).roles("USER", "ADMIN").build();
        return new InMemoryUserDetailsManager(user1, user2, user3); // [cite: 44]
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(c -> c.disable()).cors(c -> c.disable()); // [cite: 50]

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/poly/**").authenticated() // Bài 2: Bảo vệ /poly/** [cite: 130]
                .anyRequest().permitAll() // [cite: 131]
        );

        http.formLogin(form -> form
                .loginPage("/login/form") // [cite: 215]
                .loginProcessingUrl("/login/check") // [cite: 216]
                .defaultSuccessUrl("/login/success", true) // [cite: 217]
                .failureUrl("/login/failure") // [cite: 218]
                .usernameParameter("username") // [cite: 220]
                .passwordParameter("password") // [cite: 221]
                .permitAll()
        );

        http.rememberMe(rm -> rm
                .rememberMeParameter("remember-me") // [cite: 227]
                .tokenValiditySeconds(3 * 24 * 60 * 60) // 3 ngày [cite: 225]
        );

        http.logout(logout -> logout
                .logoutUrl("/logout") // [cite: 231]
                .logoutSuccessUrl("/login/exit") // [cite: 232]
        );

        return http.build();
    }
}