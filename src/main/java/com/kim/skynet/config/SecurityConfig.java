
package com.kim.skynet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class SecurityConfig {

   @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/css/**", "/js/**", "/img/**","/adminlte/**" ).permitAll()

                // RUTAS PARA ADMIN
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/visitas").hasRole("ADMIN")

                // RUTAS PARA USUARIOS NORMALES
                .requestMatchers("/clientes/**").hasRole("SUPERVISOR")
                .requestMatchers("/visitas/nueva").hasRole("SUPERVISOR")
                .requestMatchers("/visitas").hasRole("SUPERVISOR")
                    
                .requestMatchers("/visitas-tecnicos/**").hasRole("TECNICO")

                // CUALQUIER OTRA RUTA REQUIERE LOGIN
                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")        // tu template login.html
                .defaultSuccessUrl("/inicio", true)
                .permitAll()
            )

            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
        
            .csrf(csrf -> csrf
            .ignoringRequestMatchers("/visitas-tecnicos/**")
             );

        return http.build();
    }
    

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
    }
}
