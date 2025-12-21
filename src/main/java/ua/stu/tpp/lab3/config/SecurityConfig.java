package ua.stu.tpp.lab3.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;
import java.util.Base64;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests((requests) -> requests
                .requestMatchers("/register", "/css/**", "/js/**").permitAll() // Доступно всім [cite: 21]
                .requestMatchers("/club/delete/**", "/club/new").hasRole("ADMIN") // Тільки Адмін видаляє/створює 
                .anyRequest().authenticated() // Все інше - тільки після входу [cite: 22]
            )
            .formLogin((form) -> form
                .loginPage("/login") // Наша сторінка входу
                .permitAll()
            )
            .logout((logout) -> logout.permitAll());

        return http.build();
    }

    // Підключення до нашої таблиці users в БД
    @Bean
    public UserDetailsService userDetailsService(DataSource dataSource) {
        JdbcUserDetailsManager users = new JdbcUserDetailsManager(dataSource);
        users.setUsersByUsernameQuery("SELECT username, password, true FROM users WHERE username = ?");
        users.setAuthoritiesByUsernameQuery("SELECT username, role FROM users WHERE username = ?");
        return users;
    }

    // Кодувальник паролів (Base64 для оцінки "відмінно" [cite: 30])
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new PasswordEncoder() {
            @Override
            public String encode(CharSequence rawPassword) {
                return Base64.getEncoder().encodeToString(rawPassword.toString().getBytes());
            }

            @Override
            public boolean matches(CharSequence rawPassword, String encodedPassword) {
                String encodedRaw = encode(rawPassword);
                return encodedRaw.equals(encodedPassword);
            }
        };
    }
}