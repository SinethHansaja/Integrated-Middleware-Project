package com.example.integration_service.adapter.tcp;

import org.springframework.integration.annotation.MessagingGateway;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.config.EnableIntegration;
import org.springframework.integration.ip.tcp.TcpOutboundGateway;
import org.springframework.integration.ip.tcp.connection.TcpNetClientConnectionFactory;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableIntegration
public class WmsClient {

	@Bean
	public TcpNetClientConnectionFactory wmsClientCf() {
		TcpNetClientConnectionFactory cf = new TcpNetClientConnectionFactory("localhost", 9090);
		cf.setSoTimeout(5000);
		return cf;
	}

	@Bean
	public MessageChannel wmsRequests() {
		return new DirectChannel();
	}

	@Bean
	@ServiceActivator(inputChannel = "wmsRequests")
	public MessageHandler wmsOutbound(TcpNetClientConnectionFactory wmsClientCf) {
		TcpOutboundGateway gate = new TcpOutboundGateway();
		gate.setConnectionFactory(wmsClientCf);
		gate.setRemoteTimeout(5000);
		return gate;
	}

	@MessagingGateway(defaultRequestChannel = "wmsRequests")
	public interface WmsGateway {
		String send(String payload);
	}
}


