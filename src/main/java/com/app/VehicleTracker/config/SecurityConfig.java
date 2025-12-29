package com.app.VehicleTracker.config;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.app.VehicleTracker.filter.JwtFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter; 
    
    
    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        //return
                // http
                //         .csrf(AbstractHttpConfigurer::disable)
                //         .authorizeHttpRequests(request -> request
                //                 .requestMatchers("/register").permitAll().    // For development purpose i need to permit without auth because the bcrypt password i got from internet was clashing with the one spring bcrypt class / interface  provides. again a good learing :) 
                //                 .anyRequest().authenticated())
                //         .httpBasic(Customizer.withDefaults())
                //         .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                //         .build();

            return http.csrf(customizer -> customizer.disable()).
                authorizeHttpRequests(request -> request
                    .requestMatchers("register" , "login").permitAll().anyRequest().authenticated()).
                httpBasic(Customizer.withDefaults()).sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class).build();
        
    }
//                
//    @Bean
//    public UserDetailsService userDetailsService() {
//
//        UserDetails userDetails = User.withDefaultPasswordEncoder().username("Pratham").password("Pratham").roles("USER").build();
//        UserDetails userDetails1 = User.withDefaultPasswordEncoder().username("taheem").password("taheem").roles("USER").build();
//        return new InMemoryUserDetailsManager(userDetails, userDetails1);
//    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        provider.setUserDetailsService(userDetailsService);
        return provider;
    }

    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
            return config.getAuthenticationManager();
    }
}   
