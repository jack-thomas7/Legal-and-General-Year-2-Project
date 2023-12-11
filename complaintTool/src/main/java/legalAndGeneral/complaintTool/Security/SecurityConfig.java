package legalAndGeneral.complaintTool.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.web.SecurityFilterChain;


import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    public static final String[] ENDPOINTS_WHITELIST = {"/","/403", "/complaint/confirmation", "/js/**", "/css/**", "/images/**"};

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(request -> request
                        .requestMatchers(ENDPOINTS_WHITELIST).permitAll()
                        .requestMatchers("/complaints").hasAnyRole("Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/complaint").hasAnyRole("Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/complaints/{id}").hasAnyRole("Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/complaints/edit/{id}").hasAnyRole("Admin", "AssessorT2")
                        .requestMatchers("/home").hasAnyRole("Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/search").hasAnyRole("Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/updateComplaint").permitAll() // Allow all users, including non-authenticated users
                        .anyRequest().hasRole("Admin")
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .permitAll()
                        .defaultSuccessUrl("/home", false))
                .logout(logout -> logout
                        .permitAll()
                        .logoutSuccessUrl("/login"))
                .exceptionHandling(exceptionHandling -> exceptionHandling
                        .accessDeniedPage("/403"))
                .csrf().disable(); // Disable CSRF for now, you may enable it later with proper configuration

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails Admin = User.withDefaultPasswordEncoder()
                .username("Admin")
                .password("password")
                .roles("Admin")
                .build();

        UserDetails AssessorT2 = User.withDefaultPasswordEncoder()
                .username("AssessorT2")
                .password("password")
                .roles("AssessorT2", "AssessorT1")
                .build();

        UserDetails AssessorT1 = User.withDefaultPasswordEncoder()
                .username("AssessorT1")
                .password("password")
                .roles("AssessorT1")
                .build();

        return new InMemoryUserDetailsManager(Admin, AssessorT1, AssessorT2);
    }
}


