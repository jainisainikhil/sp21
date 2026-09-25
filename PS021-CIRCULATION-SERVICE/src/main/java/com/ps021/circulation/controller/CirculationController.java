package com.ps021.circulation.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ps021.circulation.entity.Circulation;
import com.ps021.circulation.service.CirculationService;

@RestController
@RequestMapping("/circulation")
public class CirculationController {

    private final CirculationService service;

    public CirculationController(CirculationService service) {
        this.service = service;
    }

    // Issue a resource
    @PostMapping("/issue")
    public ResponseEntity<Circulation> issueResource(
            @RequestBody Circulation circulation) {

        return ResponseEntity.ok(
                service.issueResource(circulation)
        );
    }

    // Get all circulation records
    @GetMapping("/all")
    public ResponseEntity<List<Circulation>> getAllCirculations() {

        return ResponseEntity.ok(
                service.getAllCirculations()
        );
    }

    // Get circulation by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCirculationById(
            @PathVariable Long id) {

        Circulation circulation =
                service.getCirculationById(id);

        if (circulation == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(circulation);
    }

    // Return a resource
    @PutMapping("/return/{id}")
    public ResponseEntity<?> returnResource(
            @PathVariable Long id) {

        Circulation circulation =
                service.returnResource(id);

        if (circulation == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(circulation);
    }

    // Delete circulation record
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCirculation(
            @PathVariable Long id) {

        boolean deleted =
                service.deleteCirculation(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                "Circulation record deleted successfully"
        );
    }
}