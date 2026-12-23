package com.edutech.progressive.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.edutech.progressive.jwt.JwtRequestFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtRequestFilter jwtRequestFilter;

    @Override
    protected void configure(AuthenticationManagerBuilder auth)
            throws Exception {

        auth.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder);
    }

    @Override
    protected void configure(HttpSecurity http)
            throws Exception {

        http
            .cors()
            .and()
            .csrf().disable()

            .authorizeRequests()

            .antMatchers(
                    "/user/register",
                    "/user/login"
            ).permitAll()

            .antMatchers(
                    org.springframework.http.HttpMethod.GET,
                    "/team/**",
                    "/cricketer/**",
                    "/match/**"
            ).hasAnyRole("USER", "ADMIN")

            .antMatchers(
                    org.springframework.http.HttpMethod.POST,
                    "/team/**",
                    "/cricketer/**",
                    "/match/**"
            ).hasRole("ADMIN")

            .antMatchers(
                    org.springframework.http.HttpMethod.PUT,
                    "/team/**",
                    "/cricketer/**",
                    "/match/**"
            ).hasRole("ADMIN")

            .antMatchers(
                    org.springframework.http.HttpMethod.DELETE,
                    "/team/**",
                    "/cricketer/**",
                    "/match/**"
            ).hasRole("ADMIN")

            .antMatchers(
                    "/vote/**",
                    "/ticket/**"
            ).hasAnyRole("USER", "ADMIN")

            .anyRequest()
            .authenticated()

            .and()

            .sessionManagement()
            .sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
            );

        http.addFilterBefore(
                jwtRequestFilter,
                UsernamePasswordAuthenticationFilter.class);
    }

    @Override
    @org.springframework.context.annotation.Bean
    public AuthenticationManager authenticationManagerBean()
            throws Exception {

        return super.authenticationManagerBean();
    }
}
