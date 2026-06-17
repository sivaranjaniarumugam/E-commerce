package com.example.ecommerce.config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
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
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/userlogin", "/register", "/css/**", "/images/**").permitAll()
                .requestMatchers("/products/add", "/product/delete/**", "/product/edit/**", "/admin").hasRole("ADMIN")
                .requestMatchers("/addtocart/**", "/viewcart").hasRole("USER")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/userlogin")
                .loginProcessingUrl("/ulogin")
                .defaultSuccessUrl("/products", true)
                .permitAll()
            )
            .logout(logout -> logout.logoutSuccessUrl("/userlogin").permitAll());
        return http.build();
    }
}