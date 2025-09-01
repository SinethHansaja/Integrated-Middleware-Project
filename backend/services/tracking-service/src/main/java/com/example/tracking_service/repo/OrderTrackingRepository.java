package com.example.tracking_service.repo;

import com.example.tracking_service.model.OrderTracking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderTrackingRepository extends JpaRepository<OrderTracking, String> {
}


