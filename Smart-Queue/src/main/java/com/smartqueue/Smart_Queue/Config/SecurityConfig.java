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

    private final JWTAuthFilter jwtAuthFilter;

    @Autowired

    public SecurityConfig(JWTAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.
                //Disable CSRF for Rest Api
                        csrf(csrf -> csrf.disable())

                // Stateless JWT authentication
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )
                //API Access Permissions
                .authorizeHttpRequests(authorize -> authorize.requestMatchers("/api/auth/**").permitAll()

                        //Permissions for Admin Api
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
