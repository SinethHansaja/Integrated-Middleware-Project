package com.example.ros_mock.web;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/ros")
public class RosController {

	@GetMapping(value = "/optimize-route/{orderId}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Map<String, String> optimize(@PathVariable("orderId") String orderId) {
		return Map.of("optimizedRoute", "Route-for-" + orderId);
	}
}


