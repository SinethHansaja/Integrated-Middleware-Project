package com.example.integration_service.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

	public static final String ORDERS_EXCHANGE = "orders.exchange";
	public static final String ORDER_SUBMITTED_RK = "order.submitted";
	public static final String ORDER_SUBMITTED_QUEUE = "orders.submitted.q";

	@Bean
	public DirectExchange ordersExchange() {
		return new DirectExchange(ORDERS_EXCHANGE, true, false);
	}

	@Bean
	public Queue orderSubmittedQueue() {
		return new Queue(ORDER_SUBMITTED_QUEUE, true);
	}

	@Bean
	public Binding orderSubmittedBinding(Queue orderSubmittedQueue, DirectExchange ordersExchange) {
		return BindingBuilder.bind(orderSubmittedQueue).to(ordersExchange).with(ORDER_SUBMITTED_RK);
	}
}


