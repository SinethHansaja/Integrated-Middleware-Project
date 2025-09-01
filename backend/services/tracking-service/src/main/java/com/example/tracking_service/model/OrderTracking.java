package com.example.tracking_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;

@Entity
@Table(name = "order_tracking")
public class OrderTracking {

	@Id
	@Column(name = "order_id", nullable = false, length = 128)
	private String orderId;

	@Column(name = "status", nullable = false, length = 128)
	private String status;

	@Column(name = "updated_at", nullable = false)
	private OffsetDateTime updatedAt;

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public OffsetDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(OffsetDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
}


