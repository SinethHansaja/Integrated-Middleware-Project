package com.example.notification_service.messaging;

import com.example.notification_service.config.RabbitConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderUpdatesListener {

	private static final Logger logger = LoggerFactory.getLogger(OrderUpdatesListener.class);

	private final SimpMessagingTemplate messagingTemplate;

	public OrderUpdatesListener(SimpMessagingTemplate messagingTemplate) {
		this.messagingTemplate = messagingTemplate;
	}

	@RabbitListener(queues = RabbitConfig.ORDER_UPDATED_QUEUE)
	public void onOrderUpdated(String message) {
		logger.info("[Notification] Broadcasting update: {}", message);
		messagingTemplate.convertAndSend("/topic/updates", message);
	}
}


