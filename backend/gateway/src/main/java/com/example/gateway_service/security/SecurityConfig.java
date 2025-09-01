package com.example.gateway_service.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http, JwtAuthFilter jwtAuthFilter) {
		return http
			.csrf(ServerHttpSecurity.CsrfSpec::disable)
			.authorizeExchange(ex -> ex
				.pathMatchers("/actuator/**", "/ws/**").permitAll()
				.anyExchange().authenticated()
			)
			.addFilterAt(jwtAuthFilter, ServerHttpSecurity.WebFilterChainFilterOrder.AUTHENTICATION)
			.build();
	}
}


