
package com.sharvari.jwellery.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.sharvari.jwellery.dto.DesignRequestRequest;
import com.sharvari.jwellery.dto.DesignRequestResponse;
import com.sharvari.jwellery.entity.Category;
import com.sharvari.jwellery.entity.DesignRequest;
import com.sharvari.jwellery.entity.DesignerAssignment;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.CategoryRepository;
import com.sharvari.jwellery.repository.DesignRequestRepository;
import com.sharvari.jwellery.repository.DesignerAssignmentRepository;
import com.sharvari.jwellery.repository.UserRepository;

@Service
public class DesignRequestService {

    private final DesignRequestRepository designRequestRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final FileStorageService fileStorageService;
    private final DesignerAssignmentRepository assignmentRepository;

    public DesignRequestService(
            DesignRequestRepository designRequestRepository,
            UserRepository userRepository,
            CategoryRepository categoryRepository,
            FileStorageService fileStorageService,
            DesignerAssignmentRepository assignmentRepository) {

        this.designRequestRepository = designRequestRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.fileStorageService = fileStorageService;
        this.assignmentRepository = assignmentRepository;
    }

    public DesignRequestResponse createRequest(
            DesignRequestRequest request,
            MultipartFile image) {

        User customer = userRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (customer.getRole() != User.Role.CUSTOMER) {
            throw new RuntimeException("Only customers can submit design requests");
        }

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        if (!category.isActive()) {
            throw new RuntimeException("Selected category is inactive");
        }

        if (request.getJewelleryType() == null ||
                request.getJewelleryType().isBlank()) {
            throw new RuntimeException("Jewellery type is required");
        }

        if (request.getApproximateWeight() != null &&
                request.getApproximateWeight().signum() <= 0) {
            throw new RuntimeException("Weight must be greater than zero");
        }

        String imagePath = null;

        if (image != null && !image.isEmpty()) {
            imagePath = fileStorageService.storeFile(image);
        }

        DesignRequest designRequest = new DesignRequest();

        designRequest.setCustomer(customer);
        designRequest.setCategory(category);
        designRequest.setJewelleryType(request.getJewelleryType().trim());
        designRequest.setGoldType(request.getGoldType());
        designRequest.setPurity(request.getPurity());
        designRequest.setSize(request.getSize());
        designRequest.setApproximateWeight(request.getApproximateWeight());
        designRequest.setGemstoneDetails(request.getGemstoneDetails());
        designRequest.setAdditionalDetails(request.getAdditionalDetails());
        designRequest.setReferenceImagePath(imagePath);
        designRequest.setStatus("PENDING");

        DesignRequest savedRequest = designRequestRepository.save(designRequest);

        return convertToResponse(savedRequest);
    }

    public List<DesignRequestResponse> getAllRequests() {
        return designRequestRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public List<DesignRequestResponse> getCustomerRequests(Long customerId) {

        if (!userRepository.existsById(customerId)) {
            throw new RuntimeException("Customer not found");
        }

        return designRequestRepository.findByCustomerId(customerId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public DesignRequestResponse getRequestById(Long id) {

        DesignRequest request = designRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Design request not found"));

        return convertToResponse(request);
    }

    private DesignRequestResponse convertToResponse(DesignRequest request) {

        DesignRequestResponse response = new DesignRequestResponse(
                request.getId(),
                request.getCustomer().getId(),
                request.getCustomer().getFullName(),
                request.getCategory().getId(),
                request.getCategory().getName(),
                request.getJewelleryType(),
                request.getGoldType(),
                request.getPurity(),
                request.getSize(),
                request.getApproximateWeight(),
                request.getGemstoneDetails(),
                request.getAdditionalDetails(),
                request.getReferenceImagePath(),
                request.getStatus(),
                request.getCreatedAt()
        );

        Optional<DesignerAssignment> assignment =
                assignmentRepository.findByDesignRequestId(request.getId());

        if (assignment.isPresent()) {
            response.setDesignerProgress(assignment.get().getStatus());
        } else {
            response.setDesignerProgress("NOT_ASSIGNED");
        }

        return response;
    }
}