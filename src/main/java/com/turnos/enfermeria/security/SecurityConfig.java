package com.turnos.enfermeria.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import java.util.List;

@RequiredArgsConstructor
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> {
                            auth.requestMatchers(AUTH_WHITLIST).permitAll();
                            auth.requestMatchers("/ADMINISTRADOR/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/usuario/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/roles/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/macroprocesos/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/procesos/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/servicio/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/procesosAtencion/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/tutulosFormacionAcademica/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/tipoFormacionAcademica/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/servicio/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/bloqueServicio/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/seccionesServicio/**").hasRole("ADMINISTRADOR");
                            auth.requestMatchers("/contrato/**").hasAnyRole("ADMINISTRADOR", "GESTOR_TURNOS");
                            auth.requestMatchers("/procesosContrato/**").hasAnyRole("ADMINISTRADOR","GESTOR_TURNOS");
                            auth.requestMatchers("/tipoatencion/**").hasAnyRole("ADMINISTRADOR","GESTOR_TURNOS");
                            auth.requestMatchers("/tipoturno/**").hasAnyRole("ADMINISTRADOR","GESTOR_TURNOS");
                            auth.anyRequest().authenticated();
                        }
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();


    }

    private static final String[] AUTH_WHITLIST = {
            "/api/v1/auth/**",
            "/v3/api-docs/**",
            "/v3/api-docs.yaml",
            "/swagger-ui/**",
            "/swagger-ui.html"
    };

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> null; // Esto desactiva el UserDetailsService por defecto
    }

}
