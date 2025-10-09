package com.example.learnSpring.configuration;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class securityConfig {
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        return http
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/login", "/css/**", "/js/**").permitAll() // allow login + static resources
//                        .anyRequest().authenticated() // everything else needs login
//                )
//                .formLogin(form -> form
//                        .loginPage("/login")            // GET -> show custom login page
//                        .loginProcessingUrl("/login")   // POST -> Spring Security handles login
//                        .defaultSuccessUrl("/", true)   // after login redirect here
//                        .permitAll()                    // allow everyone to see login page
//                )
//                .logout(logout -> logout
//                        .logoutSuccessUrl("/login?logout") // redirect after logout
//                        .permitAll()
//                )
//                .build();
//    }
}
