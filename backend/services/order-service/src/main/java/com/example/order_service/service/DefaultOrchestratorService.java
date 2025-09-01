package com.example.order_service.service;

import com.example.order_service.messaging.OrderOrchestrator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DefaultOrchestratorService implements OrchestratorService {

	private static final Logger logger = LoggerFactory.getLogger(DefaultOrchestratorService.class);

	private final OrderOrchestrator orderOrchestrator;

	public DefaultOrchestratorService(OrderOrchestrator orderOrchestrator) {
		this.orderOrchestrator = orderOrchestrator;
	}

	@Override
	public void processOrder(String orderId) {
		logger.info("Processing order with id={} via orchestrator", orderId);
		orderOrchestrator.sendOrderSubmitted(orderId);
	}
}


