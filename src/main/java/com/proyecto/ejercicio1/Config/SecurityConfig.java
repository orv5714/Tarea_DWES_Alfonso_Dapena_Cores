package com.proyecto.ejercicio1.Config;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity

public class SecurityConfig {

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
            throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean

    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @SuppressWarnings("removal")
    @Bean

    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {
        http
                .authorizeHttpRequests(auth -> auth.requestMatchers("/public/**", "/signin/**", "/registro", "/registro/**").permitAll()
                        .requestMatchers("/usuario/edicionUsuario/**").authenticated()
                        .requestMatchers("/listadoLibros", "/listadoLibrosDto", "/findByGenero/**").permitAll()
                        .requestMatchers("/valoracion/nuevaValoracion/**").hasAnyRole("USER", "MANAGER", "ADMIN")
                        .requestMatchers("/altaLibro/**").hasAnyRole("ADMIN","MANAGER")
                        .requestMatchers("/editarLibro/**").hasAnyRole("ADMIN","MANAGER")
                        .requestMatchers("/borrarLibro/**").hasAnyRole("ADMIN","MANAGER")
                        .requestMatchers(PathRequest.toStaticResources().atCommonLocations())
                        .permitAll()
                        .requestMatchers(PathRequest.toH2Console()).hasRole("ADMIN")
                        .requestMatchers("/valoracion/libro/**").hasAnyRole("ADMIN","MANAGER","USER")
                        .requestMatchers("/generoBd/listadoGeneroBd").permitAll()       
                        .requestMatchers("/libro/**", "/generoBd/**", "/valoracion/**").hasAnyRole("MANAGER", "ADMIN")
                        .requestMatchers("/usuario/**").hasRole("ADMIN")
                        
                        .anyRequest().authenticated())
                .formLogin(httpSecurityFormLoginConfigurer -> httpSecurityFormLoginConfigurer
                        .loginPage("/signin")
                        .loginProcessingUrl("/login")
                        .failureUrl("/signin?error")
                        .defaultSuccessUrl("/public/", true).permitAll())
                .logout((logout) -> logout
                        .logoutSuccessUrl("/public/").permitAll())

                .csrf(csrf -> csrf.ignoringRequestMatchers(
                        AntPathRequestMatcher.antMatcher("/h2-console/**")))
                .httpBasic(Customizer.withDefaults());

        http.exceptionHandling(exceptions -> exceptions.accessDeniedPage("/accessError"));

        return http.build();

    }
}
