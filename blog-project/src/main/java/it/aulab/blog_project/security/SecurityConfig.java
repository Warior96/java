package it.aulab.blog_project.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final static String cspDirectives = "default-src 'self'; script-src 'self' https://kit.fontawesome.com/ https://cdn.jsdelivr.net/; style-src 'self' 'unsafe-inline' https://cdn.jsdelivr.net/; font-src 'self' https://kit.fontawesome.com/ https://ka-f.fontawesome.com/; connect-src 'self' https://ka-f.fontawesome.com/; img-src 'self' data: https://picsum.photos/ https://fastly.picsum.photos; object-src 'none'; base-uri 'self'; frame-ancestors 'self';";

    @Bean
    public PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public InMemoryUserDetailsManager userManager() {
        // utenti in memory(ram) per test/prototipazioni
        // InMemoryUserDetailsManager usa un user builder
        UserBuilder user = User.withUsername("user").password(encoder().encode("1111"));
        UserBuilder admin = User.withUsername("admin").password(encoder().encode("1111"));
        return new InMemoryUserDetailsManager(user.build(), admin.build());
    }

    @Bean
    public SecurityFilterChain configSecurityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(
                (authorize) -> authorize
                        // permettere request con uri specifico
                        .requestMatchers("/api/**").permitAll().anyRequest().authenticated())
                // .formLogin(Customizer.withDefaults()); // form default
                .formLogin((formLogin) -> formLogin
                        .loginPage("/login") // .loginProcessingUrl("/uri") in caso uri != login
                        .defaultSuccessUrl("/authors", true)
                        .permitAll())
                .logout((logout) -> logout.logoutUrl("/logout").logoutSuccessUrl("/"))
                // ignora csrf negli uri api
                .csrf((csrf) -> csrf.ignoringRequestMatchers("/api/**"))
                // Content Security Policy CSP
                .headers((headers) -> headers.xssProtection(Customizer.withDefaults())
                        .contentSecurityPolicy((csp) -> csp.policyDirectives(cspDirectives)));
        return http.build();
    }
}
