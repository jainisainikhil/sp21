
package com.ps021.fine.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.ps021.fine.entity.Fine;
import com.ps021.fine.service.FineService;

@RestController
@RequestMapping("/fine")
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @PostMapping("/add")
    public Fine addFine(@RequestBody Fine fine) {
        return fineService.addFine(fine);
    }

    @GetMapping("/all")
    public List<Fine> getAllFines() {
        return fineService.getAllFines();
    }

    @GetMapping("/{id}")
    public Fine getFineById(@PathVariable Long id) {
        return fineService.getFineById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Fine> getFinesByUserId(@PathVariable Long userId) {
        return fineService.getFinesByUserId(userId);
    }

    @GetMapping("/status/{status}")
    public List<Fine> getFinesByStatus(@PathVariable String status) {
        return fineService.getFinesByPaymentStatus(status);
    }

    @PutMapping("/pay/{id}")
    public Fine payFine(@PathVariable Long id) {
        return fineService.updatePaymentStatus(id, "PAID");
    }

    @DeleteMapping("/delete/{id}")
    public String deleteFine(@PathVariable Long id) {
        fineService.deleteFine(id);
        return "Fine deleted successfully";
    }
}

