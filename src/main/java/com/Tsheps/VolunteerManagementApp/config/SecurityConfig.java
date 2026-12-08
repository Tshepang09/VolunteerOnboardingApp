package com.Tsheps.VolunteerManagementApp.config;

import com.Tsheps.VolunteerManagementApp.filters.JwtFilter;
import com.Tsheps.VolunteerManagementApp.security.securityImpl.UserDetailsImpl;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@AllArgsConstructor
@Configuration
@EnableWebSecurity
public class SecurityConfig {

private final UserDetailsImpl userDetailsImpl;
    private final UserDetailsService userDetailsService;
    private final JwtFilter jwtFilter;


    @Bean
    public PasswordEncoder encodePassword(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSec){
        return httpSec
                .csrf(AbstractHttpConfigurer::disable)//Disabling verification via sessionID
                .authorizeHttpRequests(request -> request
                        .requestMatchers("/api/kc-onboarding/staff-login").permitAll()
                        .requestMatchers("/api/kc-onboarding/staff-register").hasRole("STAFF")
//                       // .requestMatchers("/kc-volunteers").hasAnyAuthority("STAFF", "VOLUNTEER")
//                        .requestMatchers("/training").hasAnyAuthority("STAFF", "DISCIPLE")
                        .anyRequest().authenticated())//Page/api cannot be accessed without auth
                .httpBasic(Customizer.withDefaults())//Enables REST Api access
                .formLogin(Customizer.withDefaults())//Enables the default Form login in browser
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
//
//@Bean
//    public UserDetailsService useDetailsService(){
//return InMemoryUserDetailsManager;
//}
    //the UsernamePasswordAuthenticatioFilter uses the UserDetailService to fetch the username and password in the db
    //then uses AuthenticationProvider to authenticate
    @Bean
    public AuthenticationProvider authenticationProvider(){
        //Choose an auth provider
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsImpl);
        //Set password encoder details
        authProvider.setPasswordEncoder(encodePassword());
    return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig){
        return authConfig.getAuthenticationManager();
    }
}
