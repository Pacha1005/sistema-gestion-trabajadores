package com.utp.tarea.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.utp.tarea.security.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

    http
        .csrf(csrf -> csrf.disable())
        .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        )
        .authorizeHttpRequests(auth -> auth

            // Rutas públicas
            .requestMatchers(
                "/api/auth/**",      // LOGIN JWT
                "/login", "/login/**",
                "/css/**", "/js/**", "/images/**", "/webjars/**"
            ).permitAll()

            // Página raíz
            .requestMatchers("/", "/users/register").permitAll()

            //  VER LISTA es PÚBLICO (sin login)
            .requestMatchers("/trabajadores").permitAll()
            
            // ACCIONES requieren ADMIN (con JWT token)
            .requestMatchers(
                "/trabajadores/nuevo",
                "/trabajadores/guardar",
                "/trabajadores/editar/**",
                "/trabajadores/eliminar/**",
                "/trabajadores/buscar"
            ).hasRole("ADMIN")

            .requestMatchers("/admin/**").hasRole("ADMIN")

            .requestMatchers("/tasks/**").authenticated()

   
            .anyRequest().authenticated()
        )
        // ⬇ AQUÍ VA EL EXCEPTION HANDLING
        .exceptionHandling(exception -> exception
            .authenticationEntryPoint((request, response, authException) -> {
                response.sendRedirect("/login");
            })
        )
        // ⬇ Y LUEGO EL FILTRO JWT
        .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

    return http.build();
}

}
