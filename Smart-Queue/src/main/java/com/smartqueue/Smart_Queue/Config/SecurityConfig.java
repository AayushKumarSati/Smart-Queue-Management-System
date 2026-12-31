package com.smartqueue.Smart_Queue.Config;

import com.mysql.cj.Session;
import com.smartqueue.Smart_Queue.Service.JWTAuthFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    //inject jwt filter
    private final JWTAuthFilter jwtAuthFilter;

    //constructor injection

    @Autowired

    public SecurityConfig(JWTAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }


    //use for hashing password
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    //to defins complete security configuration for the spring security
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.
                //Disable CSRF for Rest Api because we use the bearer token if we use cookies based auth then enabled it
                        csrf(csrf -> csrf.disable())

                // Stateless JWT authentication means do not maintain session Spring Security server-side HTTP
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )
                //API Access Permissions public api
                .authorizeHttpRequests(authorize -> authorize.requestMatchers("/api/auth/**").permitAll()

                        //Permissions for Admin Api only for admin access user
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        // Service Management APIs

                        // Only ADMIN can create services
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/services/create"
                        ).hasRole("ADMIN")

                        // Only ADMIN can update services
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/services/*"
                        ).hasRole("ADMIN")

                        // Only ADMIN can activate/deactivate services
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/services/*/status"
                        ).hasRole("ADMIN")

                        // All authenticated roles can view services
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/services/**"
                        ).hasAnyRole("ADMIN", "STAFF", "CUSTOMER")
                        // STAFF and ADMIN APIs
                        // Book Appointment
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/appointments/booked"
                        ).hasAnyRole("ADMIN", "CUSTOMER")

                        // View All Appointments
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/appointments/showall"
                        ).hasAnyRole("ADMIN", "STAFF")

                        // View Appointment By ID
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/appointments/*"
                        ).hasAnyRole("ADMIN", "STAFF", "CUSTOMER")

                        // Cancel Appointment
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/appointments/*/cancel"
                        ).hasAnyRole("ADMIN", "STAFF", "CUSTOMER")

                        // Reschedule Appointment
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/appointments/*/reschedule"
                        ).hasAnyRole("ADMIN", "CUSTOMER")
                        // Queue Management - ADMIN and STAFF
                        .requestMatchers("/api/queue/**")
                        .hasAnyRole("ADMIN", "STAFF")

                        // Token Management - ADMIN and STAFF
                        .requestMatchers("/api/tokens/**")
                        .hasAnyRole("ADMIN", "STAFF")
                        // All remaining APIs require login
                        .anyRequest().authenticated()
                )

                // Add JWT filter
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
