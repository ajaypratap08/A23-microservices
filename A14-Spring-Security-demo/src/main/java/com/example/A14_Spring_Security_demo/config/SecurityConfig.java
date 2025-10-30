package com.example.A14_Spring_Security_demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    UserDetailsService userDetailsService;

    @Bean
    public AuthenticationProvider AuthProvider(){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();//this connect to db and return object
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http.csrf(csrf -> csrf.disable()); // Disable CSRF
                http.authorizeHttpRequests(request ->request.anyRequest().authenticated()); // All requests must be authenticated);
                http.httpBasic(Customizer.withDefaults()); // Basic Auth (Postman)
                http.sessionManagement(session ->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // No session saved);

           return http.build();
    }

//    @Bean
//    public UserDetailsService userDetailsService(){
//        UserDetails user = User.withDefaultPasswordEncoder()
//                .username("navin")
//                .password("n@123")
//                .roles("USER")
//                .build();
//        UserDetails admin = User.withDefaultPasswordEncoder()
//                .username("ajay")
//                .password("a@123")
//                .roles("ADMIN")
//                .build();
//        UserDetails user3 = User.withDefaultPasswordEncoder()
//                .username("bhuvi")
//                .password("b@123")
//                .roles("admin","user")
//                .build();
//        return new InMemoryUserDetailsManager(user,admin,user3); // indirectly this return userDetailService
//    }

}
