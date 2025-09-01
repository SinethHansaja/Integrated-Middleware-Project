package com.example.gateway_service.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

	@Bean
	public RouteLocator customRoutes(RouteLocatorBuilder builder) {
		return builder.routes()
			.route("orders", r -> r.path("/orders/**").uri("lb://order-service"))
			.route("tracking", r -> r.path("/tracking/**").uri("lb://tracking-service"))
			.route("notify", r -> r.path("/notify/**").uri("lb://notification-service"))
			.build();
	}
}


