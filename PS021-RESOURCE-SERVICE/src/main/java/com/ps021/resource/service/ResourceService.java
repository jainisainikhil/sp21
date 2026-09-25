package com.ps021.resource.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ps021.resource.entity.Resource;
import com.ps021.resource.repository.ResourceRepository;

@Service
public class ResourceService {

    private final ResourceRepository repository;

    public ResourceService(ResourceRepository repository) {
        this.repository = repository;
    }

    // Add resource
    public Resource addResource(Resource resource) {

        if (resource.getAvailableQuantity() == null) {
            resource.setAvailableQuantity(resource.getQuantity());
        }

        return repository.save(resource);
    }

    // Get all resources
    public List<Resource> getAllResources() {
        return repository.findAll();
    }

    // Get resource by ID
    public Resource getResourceById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update resource
    public Resource updateResource(Long id, Resource resource) {

        Resource existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setTitle(resource.getTitle());
        existing.setAuthor(resource.getAuthor());
        existing.setCategory(resource.getCategory());
        existing.setQuantity(resource.getQuantity());
        existing.setAvailableQuantity(resource.getAvailableQuantity());

        return repository.save(existing);
    }

    // Delete resource
    public boolean deleteResource(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}