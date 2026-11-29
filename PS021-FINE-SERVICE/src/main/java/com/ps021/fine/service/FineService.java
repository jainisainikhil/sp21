package com.ps021.fine.service;



import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ps021.fine.entity.Fine;
import com.ps021.fine.repository.FineRepository;

@Service
public class FineService {

    private final FineRepository fineRepository;

    private static final BigDecimal FINE_PER_DAY = BigDecimal.valueOf(5);

    public FineService(FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    // Create a new fine
    public Fine addFine(Fine fine) {

        fine.setFineAmount(
            FINE_PER_DAY.multiply(BigDecimal.valueOf(fine.getOverdueDays()))
        );

        fine.setFineDate(LocalDate.now());
        fine.setPaymentStatus("UNPAID");

        return fineRepository.save(fine);
    }

    // Get all fines
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    // Get fine by ID
    public Fine getFineById(Long id) {
        return fineRepository.findById(id).orElse(null);
    }

    // Get fines by student ID
    public List<Fine> getFinesByUserId(Long userId) {
        return fineRepository.findByUserId(userId);
    }

    // Get fines by payment status
    public List<Fine> getFinesByPaymentStatus(String status) {
        return fineRepository.findByPaymentStatus(status);
    }

    // Update payment status
    public Fine updatePaymentStatus(Long id, String status) {

        Fine fine = fineRepository.findById(id).orElse(null);

        if (fine != null) {
            fine.setPaymentStatus(status);
            return fineRepository.save(fine);
        }

        return null;
    }

    // Delete fine
    public void deleteFine(Long id) {
        fineRepository.deleteById(id);
    }
}
