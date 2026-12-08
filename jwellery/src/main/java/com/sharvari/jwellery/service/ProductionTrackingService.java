
package com.sharvari.jwellery.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.ProductionTrackingRequest;
import com.sharvari.jwellery.dto.ProductionTrackingResponse;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.entity.ProductionTracking;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.repository.ProductionTrackingRepository;

@Service
public class ProductionTrackingService {

    private final ProductionTrackingRepository trackingRepository;
    private final JwelleryOrderRepository orderRepository;

    private final List<String> validStatuses = Arrays.asList(
            "CONFIRMED",
            "IN_PRODUCTION",
            "QUALITY_CHECK",
            "READY",
            "DELIVERED"
    );

    public ProductionTrackingService(
            ProductionTrackingRepository trackingRepository,
            JwelleryOrderRepository orderRepository) {

        this.trackingRepository = trackingRepository;
        this.orderRepository = orderRepository;
    }

    public ProductionTrackingResponse updateProductionStatus(
            ProductionTrackingRequest request) {

        if (request.getOrderId() == null) {
            throw new RuntimeException("Order ID is required.");
        }

        if (request.getProductionStatus() == null ||
                !validStatuses.contains(
                        request.getProductionStatus().trim().toUpperCase())) {
            throw new RuntimeException("Invalid production status.");
        }

        JwelleryOrder order = orderRepository
                .findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found."));

        ProductionTracking tracking = trackingRepository
                .findByOrderId(request.getOrderId())
                .orElseGet(ProductionTracking::new);

        tracking.setOrder(order);
        tracking.setProductionStatus(
                request.getProductionStatus().trim().toUpperCase());
        tracking.setRemarks(request.getRemarks());

        ProductionTracking saved = trackingRepository.save(tracking);

        return convertToResponse(saved);
    }

    public ProductionTrackingResponse getTrackingByOrderId(Long orderId) {

        ProductionTracking tracking = trackingRepository
                .findByOrderId(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Production tracking not found."));

        return convertToResponse(tracking);
    }

    public List<ProductionTrackingResponse> getAllTracking() {

        return trackingRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private ProductionTrackingResponse convertToResponse(
            ProductionTracking tracking) {

        return new ProductionTrackingResponse(
                tracking.getId(),
                tracking.getOrder().getId(),
                tracking.getOrder().getOrderNumber(),
                tracking.getProductionStatus(),
                tracking.getRemarks(),
                tracking.getLastUpdated()
        );
    }
}
