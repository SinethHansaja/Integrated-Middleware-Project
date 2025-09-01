package com.example.cms_mock.ws;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class CmsEndpoint {

	private static final String NAMESPACE = "http://example.com/cms";

	@PayloadRoot(namespace = NAMESPACE, localPart = "createOrderRequest")
	@ResponsePayload
	public String createOrder(@RequestPayload String orderId) {
		return "CMS_ORDER_" + orderId;
	}
}


