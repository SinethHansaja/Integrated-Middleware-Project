package com.example.integration_service.messaging;

import com.example.integration_service.adapter.rest.RosClient;
import com.example.integration_service.adapter.soap.CmsClient;
import com.example.integration_service.adapter.tcp.WmsClient.WmsGateway;
import com.example.integration_service.config.RabbitConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderSubmittedListener {

	private static final Logger logger = LoggerFactory.getLogger(OrderSubmittedListener.class);

	private final CmsClient cmsClient;
	private final RosClient rosClient;
	private final WmsGateway wmsGateway;
	private final RabbitTemplate rabbitTemplate;

	public OrderSubmittedListener(CmsClient cmsClient, RosClient rosClient, WmsGateway wmsGateway, RabbitTemplate rabbitTemplate) {
		this.cmsClient = cmsClient;
		this.rosClient = rosClient;
		this.wmsGateway = wmsGateway;
		this.rabbitTemplate = rabbitTemplate;
	}

	@RabbitListener(queues = RabbitConfig.ORDER_SUBMITTED_QUEUE)
	public void onOrderSubmitted(String orderId) {
		logger.info("[Integration] Received order submitted: {}", orderId);
		String cmsRes = cmsClient.submitOrderToCms(orderId);
		String rosRes = rosClient.optimizeRoute(orderId);
		String wmsRes = wmsGateway.send(orderId);
		String combined = String.format("cms=%s;ros=%s;wms=%s", cmsRes, rosRes, wmsRes);
		logger.info("[Integration] Aggregated responses: {}", combined);
		rabbitTemplate.convertAndSend(RabbitConfig.ORDERS_EXCHANGE, "order.processed", combined);
	}
}


