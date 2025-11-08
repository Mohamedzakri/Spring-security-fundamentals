package it.med.spring_security_interview.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import it.med.spring_security_interview.service.UserService;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

	private final UserService customUserDetailsService;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth.requestMatchers("/api/public").permitAll().requestMatchers("/api/user")
				.hasAnyRole("USER", "ADMIN").requestMatchers("/api/admin").hasRole("ADMIN")
				.requestMatchers("/api/security-objects").hasRole("ADMIN").anyRequest().authenticated()).httpBasic();

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	/*
	 * @Bean UserDetailsService detailsService() { UserDetails user =
	 * User.builder().username("user").password(passwordEncoder().encode("password")
	 * ) .roles("USER").build();
	 * 
	 * UserDetails admin =
	 * User.builder().username("admin").password(passwordEncoder().encode("admin123"
	 * )) .roles("ADMIN", "USER").build();
	 * 
	 * UserDetails manager =
	 * User.builder().username("manager").password(passwordEncoder().encode(
	 * "manager")) .roles("MANAGER").build();
	 * 
	 * return new InMemoryUserDetailsManager(user, admin, manager); }
	 */
}
