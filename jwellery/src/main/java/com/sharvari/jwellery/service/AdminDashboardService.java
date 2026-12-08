
package com.sharvari.jwellery.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.AdminDashboardResponse;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.entity.Payment;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.DesignRequestRepository;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.repository.PaymentRepository;
import com.sharvari.jwellery.repository.UserRepository;

@Service
public class AdminDashboardService {

    private final UserRepository userRepository;
    private final DesignRequestRepository designRequestRepository;
    private final JwelleryOrderRepository jwelleryOrderRepository;
    private final PaymentRepository paymentRepository;

    public AdminDashboardService(
            UserRepository userRepository,
            DesignRequestRepository designRequestRepository,
            JwelleryOrderRepository jwelleryOrderRepository,
            PaymentRepository paymentRepository) {

        this.userRepository = userRepository;
        this.designRequestRepository = designRequestRepository;
        this.jwelleryOrderRepository = jwelleryOrderRepository;
        this.paymentRepository = paymentRepository;
    }

    public AdminDashboardResponse getDashboardStatistics() {

        long totalCustomers = userRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == User.Role.CUSTOMER)
                .count();

        long totalDesignRequests =
                designRequestRepository.count();

        List<JwelleryOrder> orders =
                jwelleryOrderRepository.findAll();

        long totalOrders = orders.size();

        List<Payment> payments =
                paymentRepository.findAll();

        long totalPayments = payments.size();

        BigDecimal totalRevenue = BigDecimal.ZERO;
        BigDecimal totalAdvanceCollected = BigDecimal.ZERO;
        BigDecimal totalPendingBalance = BigDecimal.ZERO;

        for (JwelleryOrder order : orders) {

            totalRevenue = totalRevenue.add(order.getTotalAmount());

            totalAdvanceCollected = totalAdvanceCollected
                    .add(order.getAdvancePaid());

            totalPendingBalance = totalPendingBalance
                    .add(order.getRemainingBalance());
        }

        return new AdminDashboardResponse(
                totalCustomers,
                totalDesignRequests,
                totalOrders,
                totalPayments,
                totalRevenue,
                totalAdvanceCollected,
                totalPendingBalance
        );
    }
}
