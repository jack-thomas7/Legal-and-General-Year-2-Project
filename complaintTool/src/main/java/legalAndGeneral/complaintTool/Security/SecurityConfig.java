package legalAndGeneral.complaintTool.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.jdbc.JdbcDaoImpl;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;
//NEED TO PRUNE THESE IMPORTS (COPIED FROM TUTORIAL)

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    public static final String[] ENDPOINTS_WHITELIST = {"/","/403"};
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(request -> request
                        .requestMatchers(ENDPOINTS_WHITELIST).permitAll()
                        .requestMatchers("/js/**").permitAll()
                        .requestMatchers("/complaints").hasAnyRole( "Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/complaints/{id}").hasAnyRole( "Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/complaints/{id}/update").hasAnyRole("Admin", "AssessorT2")
                        .anyRequest().hasRole("Admin")
)//.csrf().disable()
                .formLogin(form -> form.loginPage("/login")
                        .permitAll())
                .logout((l) -> l.permitAll()
                        .logoutSuccessUrl("/tempchange"))
                .exceptionHandling()
                .accessDeniedPage("/403");

        return http.build();
    }
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails Admin = User.withDefaultPasswordEncoder()
                .username("Admin")
                .password("password")
                .roles("Admin")
                .build();

        UserDetails TestUser = User.withDefaultPasswordEncoder()
                .username("TestUser")
                .password("password")
                .roles("TestUser")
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

    return new InMemoryUserDetailsManager(Admin, AssessorT1, AssessorT2, TestUser);
    }
}


