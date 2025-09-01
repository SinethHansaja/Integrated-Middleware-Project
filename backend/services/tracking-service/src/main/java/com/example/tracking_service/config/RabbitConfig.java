package com.example.tracking_service.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

	public static final String ORDERS_EXCHANGE = "orders.exchange";
	public static final String ORDER_EVENTS_RK = "order.events";
	public static final String ORDER_EVENTS_QUEUE = "orders.events.q";

	@Bean
	public DirectExchange ordersExchange() {
		return new DirectExchange(ORDERS_EXCHANGE, true, false);
	}

	@Bean
	public Queue orderEventsQueue() {
		return new Queue(ORDER_EVENTS_QUEUE, true);
	}

	@Bean
	public Binding orderEventsBinding(Queue orderEventsQueue, DirectExchange ordersExchange) {
		return BindingBuilder.bind(orderEventsQueue).to(ordersExchange).with(ORDER_EVENTS_RK);
	}
}


