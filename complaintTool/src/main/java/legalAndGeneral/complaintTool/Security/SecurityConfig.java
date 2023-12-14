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


import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import javax.sql.DataSource;



@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private DataSource dataSource;

    public static final String[] ENDPOINTS_WHITELIST = {"/","/403", "/complaint/confirmation", "/js/**", "/css/**", "/images/**", "/emailForm", "/submit-email"};
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(request -> request
                        .requestMatchers(ENDPOINTS_WHITELIST).permitAll()
                        .requestMatchers("/complaints").hasAnyRole( "Admin", "AssessorT2", "AssessorT1", "Customer")
                        .requestMatchers("/complaint").hasAnyRole( "Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/complaints/{id}").hasAnyRole( "Admin", "AssessorT2", "AssessorT1", "Customer")
                        .requestMatchers("/complaints/{id}/users").hasAnyRole( "Admin", "AssessorT2", "AssessorT1", "Customer")
                        .requestMatchers("/complaint/edit/{id}").hasAnyRole("Admin", "AssessorT2")
                        .requestMatchers("/home").hasAnyRole("Admin", "AssessorT2", "AssessorT1", "Customer")
                        .requestMatchers("/search").hasAnyRole("Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/updateComplaint").hasAnyRole("Admin", "AssessorT2")
                        .requestMatchers("/complaints/close/{reference}").hasAnyRole( "Admin", "AssessorT2")
                        .requestMatchers("/complaint/unlink/{reference}").hasAnyRole( "Admin", "AssessorT2")
                        .requestMatchers("/complaints/{id}/users/addUser").hasAnyRole( "Admin", "AssessorT2", "AssessorT1")
                        .requestMatchers("/comment/add/{reference}").hasAnyRole( "Admin", "AssessorT2", "AssessorT1", "Customer")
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

        // Cross-site scripting countermeasure.
        http.headers()
                .xssProtection()
                .and()
                .contentSecurityPolicy("script-src-elem 'self'");

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();

        provider.setPasswordEncoder(passwordEncoder());
        provider.setUserDetailsService(userDetailsService());


        return provider;
    }

    @Bean
    UserDetailsService userDetailsService() {

        //we can replace this with another implementation of UserDetailsService.
        //that could use JPA to access the DB, or use LDAP instead.
        //quite often, Spring will provide default implementations. Read before writing!
        //The user details service interface provides a method to get a user by username.
        //That user will contain the authorities. With that object graph, Spring Security can do the rest.

        JdbcDaoImpl jdbcUserDetails = new JdbcDaoImpl();
        jdbcUserDetails.setDataSource(dataSource);
        jdbcUserDetails.setUsersByUsernameQuery("select username, password, enabled from users where username=?");
        jdbcUserDetails.setAuthoritiesByUsernameQuery("select username, authority from user_roles where username=?");
        return jdbcUserDetails;
    }
}


