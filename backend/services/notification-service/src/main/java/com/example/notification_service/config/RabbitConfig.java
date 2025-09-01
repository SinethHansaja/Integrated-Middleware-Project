package com.example.notification_service.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

	public static final String ORDERS_EXCHANGE = "orders.exchange";
	public static final String ORDER_UPDATED_RK = "order.updated";
	public static final String ORDER_UPDATED_QUEUE = "orders.updated.q";

	@Bean
	public DirectExchange ordersExchange() {
		return new DirectExchange(ORDERS_EXCHANGE, true, false);
	}

	@Bean
	public Queue orderUpdatedQueue() {
		return new Queue(ORDER_UPDATED_QUEUE, true);
	}

	@Bean
	public Binding orderUpdatedBinding(Queue orderUpdatedQueue, DirectExchange ordersExchange) {
		return BindingBuilder.bind(orderUpdatedQueue).to(ordersExchange).with(ORDER_UPDATED_RK);
	}
}


