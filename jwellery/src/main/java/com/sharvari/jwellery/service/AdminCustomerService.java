
package com.sharvari.jwellery.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.AdminCustomerResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;

@Service
public class AdminCustomerService {

    private final UserRepository userRepository;

    public AdminCustomerService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<AdminCustomerResponse> getAllCustomers() {

        return userRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == User.Role.CUSTOMER)
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public AdminCustomerResponse getCustomerById(Long customerId) {

        User customer = userRepository.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        if (customer.getRole() != User.Role.CUSTOMER) {
            throw new RuntimeException("Customer not found");
        }

        return convertToResponse(customer);
    }

    private AdminCustomerResponse convertToResponse(User customer) {

        return new AdminCustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getCreatedAt()
        );
    }
}
