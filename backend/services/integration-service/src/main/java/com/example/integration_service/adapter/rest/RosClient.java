package com.example.integration_service.adapter.rest;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class RosClient {

	private final WebClient webClient;

	public RosClient(WebClient.Builder builder) {
		this.webClient = builder.baseUrl("http://localhost:8086/ros").build();
	}

	public String optimizeRoute(String orderId) {
		return webClient.post()
			.uri("/optimize-route")
			.bodyValue(orderId)
			.retrieve()
			.bodyToMono(String.class)
			.block();
	}
}


