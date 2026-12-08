
package com.sharvari.jwellery.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.OrderRequest;
import com.sharvari.jwellery.dto.OrderResponse;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.entity.Quotation;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.repository.QuotationRepository;

@Service
public class JwelleryOrderService {

    private final JwelleryOrderRepository orderRepository;
    private final QuotationRepository quotationRepository;

    public JwelleryOrderService(
            JwelleryOrderRepository orderRepository,
            QuotationRepository quotationRepository) {

        this.orderRepository = orderRepository;
        this.quotationRepository = quotationRepository;
    }

    public OrderResponse createOrder(OrderRequest request) {

        if (request.getQuotationId() == null) {
            throw new RuntimeException("Quotation ID is required.");
        }

        Quotation quotation = quotationRepository
                .findById(request.getQuotationId())
                .orElseThrow(() -> new RuntimeException(
                        "Quotation not found."));

        if (!"APPROVED".equals(quotation.getStatus())) {
            throw new RuntimeException(
                    "Only approved quotations can be converted into orders.");
        }

        if (orderRepository.existsByQuotationId(request.getQuotationId())) {
            throw new RuntimeException(
                    "An order already exists for this quotation.");
        }

        JwelleryOrder order = new JwelleryOrder();

        order.setOrderNumber(generateOrderNumber());
        order.setQuotation(quotation);
        order.setTotalAmount(quotation.getTotalAmount());
        order.setAdvancePaid(BigDecimal.ZERO);
        order.setRemainingBalance(quotation.getTotalAmount());
        order.setStatus("CONFIRMED");

        JwelleryOrder saved = orderRepository.save(order);

        return convertToResponse(saved);
    }

    public List<OrderResponse> getAllOrders() {

        return orderRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public OrderResponse getOrderById(Long id) {

        JwelleryOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Order not found."));

        return convertToResponse(order);
    }

    private String generateOrderNumber() {
        return "JW-" + System.currentTimeMillis();
    }

    private OrderResponse convertToResponse(JwelleryOrder order) {

        return new OrderResponse(
                order.getId(),
                order.getOrderNumber(),
                order.getQuotation().getId(),
                order.getQuotation().getDesignRequest()
                        .getCustomer().getFullName(),
                order.getTotalAmount(),
                order.getAdvancePaid(),
                order.getRemainingBalance(),
                order.getStatus(),
                order.getOrderDate()
        );
    }
}
