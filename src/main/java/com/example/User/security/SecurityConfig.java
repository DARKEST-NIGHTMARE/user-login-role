package com.example.User.security;

import com.example.User.DAO.UserRepo;
import com.example.User.entity.Users;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;
import java.util.Collections;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
//    public UserDetailsManager userDetailsManager(DataSource dataSource){
//
//        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);
//        jdbcUserDetailsManager.setUsersByUsernameQuery(
//                "select name, password from USERS where name=?");
//
//        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery(
//                "select name, password from ROLES where name=?");
//
//        return jdbcUserDetailsManager;
//    }
    public UserDetailsService userDetailsService(UserRepo userRepo) {
        return email -> {
            Users user = userRepo.findByEmail(email)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

            return new org.springframework.security.core.userdetails.User(user.getEmail(),
                    user.getPassword(),
                    user.isEnabled(),
                    true,
                    true,
                    true,
                    Collections.singletonList(new SimpleGrantedAuthority(user.getRole())));
        };
    }
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//
//        http.authorizeHttpRequests(configurer ->
//                configurer
//                        .requestMatchers("/").hasRole("USER")
//                        .requestMatchers("/").hasRole("ADMIN")
//                        .anyRequest().authenticated())
//                .exceptionHandling(configurer ->
//                        configurer.accessDeniedPage("/access-denied")
//                );
//        return http.build();
//}


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/register").permitAll()
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/users/**").hasAnyRole("ADMIN", "USER")
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }


//
//    @Bean
//    CommandLineRunner commandLineRunner(UserRepo userRepo) {
//        return args -> {
//            if (userRepo.findByEmail("admin@example.com").isEmpty()) {
//                User admin = new User();
//                admin.setName("Admin");
//                admin.setEmail("admin@example.com");
//                // Password is saved as plain text, prefixed with {noop}
//                admin.setPassword("{noop}adminpass");
//                admin.setRole("ROLE_ADMIN");
//                admin.setEnabled(true);
//                userRepo.save(admin);
//                System.out.println(">>> Created admin user: admin@example.com");
//            }
//        };
//    }


}

























