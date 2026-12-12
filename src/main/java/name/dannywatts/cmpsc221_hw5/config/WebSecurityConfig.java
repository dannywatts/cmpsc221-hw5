package name.dannywatts.cmpsc221_hw5.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurityConfig {
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(PasswordEncoder encoder) {
        return new InMemoryUserDetailsManager(
                User
                        .withUsername("admin")
                        .password( encoder.encode("P@ssw0rd") )
                        .roles("ADMIN")
                        .build(),
                User
                        .withUsername("user")
                        .password( encoder.encode("password") )
                        .build()
        );
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) {
        // Uses default-deny security architecture for extensibility
        http
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers("/", "/ticket/add", "/about", "/error", "/universal.css").permitAll()
                        .requestMatchers("/ticket/edit/{id}", "/ticket/delete/{id}").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/")
                        .permitAll()
                );
        return http.build();
    }
}
