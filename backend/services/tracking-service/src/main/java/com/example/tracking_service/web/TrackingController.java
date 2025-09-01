package com.example.tracking_service.web;

import com.example.tracking_service.model.OrderTracking;
import com.example.tracking_service.repo.OrderTrackingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class TrackingController {

	private final OrderTrackingRepository repository;

	public TrackingController(OrderTrackingRepository repository) {
		this.repository = repository;
	}

	@GetMapping("/tracking/{orderId}")
	public ResponseEntity<OrderTracking> getTracking(@PathVariable("orderId") String orderId) {
		Optional<OrderTracking> tracking = repository.findById(orderId);
		return tracking.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}
}


