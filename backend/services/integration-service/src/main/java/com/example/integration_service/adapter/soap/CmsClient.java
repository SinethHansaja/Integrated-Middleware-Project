package com.example.integration_service.adapter.soap;

import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.WebServiceTemplate;

@Component
public class CmsClient {

	private final WebServiceTemplate webServiceTemplate;

	public CmsClient() {
		Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
		// Without schemas, use Object/String payload; marshaller can be left default
		this.webServiceTemplate = new WebServiceTemplate(marshaller);
		this.webServiceTemplate.setDefaultUri("http://localhost:8085/cms");
	}

	public String submitOrderToCms(String orderId) {
		// Minimal example: send as plain String payload to mock endpoint
		Object requestPayload = orderId;
		Object response = webServiceTemplate.marshalSendAndReceive(requestPayload);
		return response != null ? response.toString() : "OK";
	}
}


