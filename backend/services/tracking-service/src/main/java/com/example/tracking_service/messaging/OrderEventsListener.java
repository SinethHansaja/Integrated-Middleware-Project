package com.example.tracking_service.messaging;

import com.example.tracking_service.config.RabbitConfig;
import com.example.tracking_service.model.OrderTracking;
import com.example.tracking_service.repo.OrderTrackingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class OrderEventsListener {

	private static final Logger logger = LoggerFactory.getLogger(OrderEventsListener.class);

	private final OrderTrackingRepository repository;

	public OrderEventsListener(OrderTrackingRepository repository) {
		this.repository = repository;
	}

	@RabbitListener(queues = RabbitConfig.ORDER_EVENTS_QUEUE)
	public void onEvent(String message) {
		// Expecting messages like: "orderId:STATUS" or JSON in real impl
		logger.info("[Tracking] Received event: {}", message);
		String[] parts = message.split(":", 2);
		if (parts.length < 2) {
			return;
		}
		String orderId = parts[0];
		String status = parts[1];
		OrderTracking tracking = repository.findById(orderId).orElseGet(OrderTracking::new);
		tracking.setOrderId(orderId);
		tracking.setStatus(status);
		tracking.setUpdatedAt(OffsetDateTime.now());
		repository.save(tracking);
	}
}


