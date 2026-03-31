package com.bethree.SchoolWebApp.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ProjectSecurityConfig {

    @Bean
    @Order(5)
    SecurityFilterChain defultSecurityFilterChain(HttpSecurity http) throws Exception{

        //give a permittion to all paths to be public ( authorized even if not authenticated)
//        http.authorizeHttpRequests(request-> request.anyRequest().permitAll());

        //make all paths private (not authorized even if authenticated)
        //http.authorizeHttpRequests(request-> request.anyRequest().denyAll());

        http.csrf().disable().authorizeHttpRequests(request-> request
                .requestMatchers("/dashboard").authenticated()
                .requestMatchers("/","/home").permitAll()
                .requestMatchers("/about").permitAll()
                .requestMatchers("/courses").permitAll()
                .requestMatchers("/holidays/**").permitAll()
                .requestMatchers("/assets/**").permitAll()
                .requestMatchers("/contact").authenticated()
                .requestMatchers("/saveMsg").authenticated()
                .requestMatchers("/login").permitAll()
                .anyRequest().authenticated()
        );

        http.formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/dashboard",true).failureUrl("/login?error=true").permitAll());
        http.logout(logout -> logout.logoutSuccessUrl("/login?logout=true").invalidateHttpSession(true).permitAll());
        http.httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    InMemoryUserDetailsManager userDetailsManager(){
        UserDetails user = User.withDefaultPasswordEncoder()
                .username("user")
                .password("1234")
                .roles("USER")
                .build();

        UserDetails admin = User.withDefaultPasswordEncoder()
                .username("admin")
                .password("4321")
                .roles("USER","ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user,admin);

    }

}
