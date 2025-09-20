package com.medapp.front.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuration Spring Security pour le front.
 * - Authentification obligatoire sur toutes les pages (sauf /css/**).
 * - Page de login par défaut de Spring Security .
 */
@Configuration
public class SecurityConfig {

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
      .csrf(csrf -> csrf.disable())
      .authorizeHttpRequests(auth -> auth
          .requestMatchers("/css/**").permitAll()
          .anyRequest().authenticated()
      )
      // formulaire de login par défaut + possibilité d'appels Basic depuis RestTemplate si besoin
      .formLogin(Customizer.withDefaults())
      .httpBasic(Customizer.withDefaults())
      .logout(logout -> logout.permitAll());
    return http.build();
  }

  /**
   * Deux utilisateurs en mémoire pour les tests.
   * {noop} indique que le mot de passe n'est pas encodé (pour démo uniquement).
   */
  
  @Bean
  public UserDetailsService users() {
    return new InMemoryUserDetailsManager(
        User.withUsername("user").password("{noop}user123").roles("USER").build(),
        User.withUsername("admin").password("{noop}admin123").roles("ADMIN").build()
    );
  }
  
}
