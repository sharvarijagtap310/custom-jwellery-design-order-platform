
package com.sharvari.jwellery.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.QuotationRequest;
import com.sharvari.jwellery.dto.QuotationResponse;
import com.sharvari.jwellery.entity.DesignRequest;
import com.sharvari.jwellery.entity.Quotation;
import com.sharvari.jwellery.repository.DesignRequestRepository;
import com.sharvari.jwellery.repository.QuotationRepository;

@Service
public class QuotationService {

    private final QuotationRepository quotationRepository;
    private final DesignRequestRepository designRequestRepository;

    public QuotationService(
            QuotationRepository quotationRepository,
            DesignRequestRepository designRequestRepository) {

        this.quotationRepository = quotationRepository;
        this.designRequestRepository = designRequestRepository;
    }

    public QuotationResponse createQuotation(QuotationRequest request) {

        if (request.getDesignRequestId() == null) {
            throw new RuntimeException("Design request ID is required.");
        }

        DesignRequest designRequest = designRequestRepository
                .findById(request.getDesignRequestId())
                .orElseThrow(() -> new RuntimeException(
                        "Design request not found."));

        if (quotationRepository.existsByDesignRequestId(
                request.getDesignRequestId())) {
            throw new RuntimeException(
                    "Quotation already exists for this design request.");
        }

        BigDecimal goldCost = validateCost(request.getGoldCost(), "Gold cost");
        BigDecimal makingCharges = validateCost(
                request.getMakingCharges(), "Making charges");
        BigDecimal gemstoneCost = validateCost(
                request.getGemstoneCost(), "Gemstone cost");
        BigDecimal otherCharges = validateCost(
                request.getOtherCharges(), "Other charges");

        BigDecimal totalAmount = goldCost
                .add(makingCharges)
                .add(gemstoneCost)
                .add(otherCharges);

        Quotation quotation = new Quotation();
        quotation.setDesignRequest(designRequest);
        quotation.setGoldCost(goldCost);
        quotation.setMakingCharges(makingCharges);
        quotation.setGemstoneCost(gemstoneCost);
        quotation.setOtherCharges(otherCharges);
        quotation.setTotalAmount(totalAmount);
        quotation.setAdminNotes(request.getAdminNotes());
        quotation.setStatus("PENDING");

        Quotation saved = quotationRepository.save(quotation);

        return convertToResponse(saved);
    }

    public List<QuotationResponse> getAllQuotations() {
        return quotationRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public QuotationResponse getQuotationByRequestId(Long requestId) {

        Quotation quotation = quotationRepository
                .findByDesignRequestId(requestId)
                .orElseThrow(() -> new RuntimeException(
                        "Quotation not found for this request."));

        return convertToResponse(quotation);
    }

    public QuotationResponse respondToQuotation(
            Long quotationId, String decision) {

        Quotation quotation = quotationRepository.findById(quotationId)
                .orElseThrow(() -> new RuntimeException(
                        "Quotation not found."));

        if (quotation.getStatus().equals("APPROVED")
                || quotation.getStatus().equals("REJECTED")) {
            throw new RuntimeException(
                    "This quotation has already received a final decision.");
        }

        if (decision == null
                || (!decision.equalsIgnoreCase("APPROVED")
                && !decision.equalsIgnoreCase("REJECTED"))) {
            throw new RuntimeException(
                    "Decision must be APPROVED or REJECTED.");
        }

        quotation.setStatus(decision.toUpperCase());

        Quotation updated = quotationRepository.save(quotation);

        return convertToResponse(updated);
    }

    private BigDecimal validateCost(BigDecimal amount, String fieldName) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException(
                    fieldName + " cannot be negative or empty.");
        }

        return amount;
    }

    private QuotationResponse convertToResponse(Quotation quotation) {

        return new QuotationResponse(
                quotation.getId(),
                quotation.getDesignRequest().getId(),
                quotation.getDesignRequest().getCustomer().getFullName(),
                quotation.getGoldCost(),
                quotation.getMakingCharges(),
                quotation.getGemstoneCost(),
                quotation.getOtherCharges(),
                quotation.getTotalAmount(),
                quotation.getAdminNotes(),
                quotation.getStatus(),
                quotation.getCreatedAt()
        );
    }
}
