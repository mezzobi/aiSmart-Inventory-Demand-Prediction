package com.aismart.config;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
    @Bean SecurityFilterChain security(HttpSecurity http)throws Exception{
        http.authorizeHttpRequests(a->a.anyRequest().permitAll())
            .csrf(c->c.ignoringRequestMatchers("/h2-console/**","/api/**"))
            .headers(h->h.frameOptions(f->f.sameOrigin()));
        return http.build();
    }
}
