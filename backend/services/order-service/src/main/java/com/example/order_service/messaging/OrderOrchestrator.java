package com.example.order_service.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderOrchestrator {

	private static final Logger logger = LoggerFactory.getLogger(OrderOrchestrator.class);

	private final RabbitTemplate rabbitTemplate;

	public OrderOrchestrator(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}

	public void sendOrderSubmitted(String orderId) {
		String exchange = "orders.exchange";
		String routingKey = "order.submitted";
		logger.info("Publishing order submitted: id={} to exchange={} rk={}", orderId, exchange, routingKey);
		rabbitTemplate.convertAndSend(exchange, routingKey, orderId);
	}
}


