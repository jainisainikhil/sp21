package com.ps021.circulation.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ps021.circulation.entity.Circulation;
import com.ps021.circulation.repository.CirculationRepository;

@Service
public class CirculationService {

    private final CirculationRepository repository;

    public CirculationService(CirculationRepository repository) {
        this.repository = repository;
    }

    // Issue resource
    public Circulation issueResource(Circulation circulation) {

        if (circulation.getIssueDate() == null) {
            circulation.setIssueDate(LocalDate.now());
        }

        if (circulation.getDueDate() == null) {
            circulation.setDueDate(
                circulation.getIssueDate().plusDays(14)
            );
        }

        if (circulation.getStatus() == null ||
            circulation.getStatus().isEmpty()) {
            circulation.setStatus("ISSUED");
        }

        return repository.save(circulation);
    }

    // Get all circulation records
    public List<Circulation> getAllCirculations() {
        return repository.findAll();
    }

    // Get circulation by ID
    public Circulation getCirculationById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Return resource
    public Circulation returnResource(Long id) {

        Circulation circulation =
                repository.findById(id).orElse(null);

        if (circulation == null) {
            return null;
        }

        circulation.setReturnDate(LocalDate.now());
        circulation.setStatus("RETURNED");

        return repository.save(circulation);
    }

    // Delete circulation record
    public boolean deleteCirculation(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
