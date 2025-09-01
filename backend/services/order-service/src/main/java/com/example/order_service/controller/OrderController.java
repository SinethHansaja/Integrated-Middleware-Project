package com.example.order_service.controller;

import com.example.order_service.service.OrchestratorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

	private final OrchestratorService orchestratorService;

	public OrderController(OrchestratorService orchestratorService) {
		this.orchestratorService = orchestratorService;
	}

	@PostMapping("/{id}")
	public ResponseEntity<Void> processOrder(@PathVariable("id") String id) {
		orchestratorService.processOrder(id);
		return ResponseEntity.accepted().build();
	}
}


