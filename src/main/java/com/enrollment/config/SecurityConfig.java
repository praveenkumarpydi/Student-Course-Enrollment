package com.enrollment.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private UserDetailsService userDetailsService;

	@SuppressWarnings("removal")
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http.csrf().disable().authorizeHttpRequests(authz -> authz
				// Public endpoints
				.requestMatchers("/api/students/register").permitAll()

				// Admin endpoints
				.requestMatchers("/api/admin/courses/**").hasRole("ADMIN")

				// Student actions
				.requestMatchers("/api/students/{studentId}/enroll/{courseId}", "/api/students/{studentId}/courses",
						"/api/students/{studentId}/unenroll/{courseId}")
				.hasRole("STUDENT")

				// Shared endpoints
				.requestMatchers("/api/courses/**", "/api/students/**").hasAnyRole("ADMIN", "STUDENT")

				.anyRequest().authenticated()).formLogin(form -> form.loginProcessingUrl("/login") // React.js will POST
																									// here
						.successHandler((request, response, authentication) -> {
							response.setStatus(HttpServletResponse.SC_OK);
						}).failureHandler((request, response, exception) -> {
							response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Authentication Failed");
						}).permitAll())
				.httpBasic(Customizer.withDefaults()).build();
	}

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				// Allow CORS from your React frontend
				registry.addMapping("/**").allowedOrigins("http://localhost:3000") // React app origin
						.allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS") // Allowed HTTP methods
						.allowedHeaders("*") // Allow all headers
						.allowCredentials(true); // Allow credentials (cookies, sessions)
			}
		};
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(5);
	}

	@Bean
	public AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}
}
