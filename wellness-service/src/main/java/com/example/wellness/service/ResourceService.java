package com.example.wellness.service;

import com.example.wellness.model.ResourceEntity;
import com.example.wellness.repository.ResourceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {

    private final ResourceRepository repo;

    // Constructor injection (Spring will automatically inject the repository)
    public ResourceService(ResourceRepository repo) {
        this.repo = repo;
    }

    // Create a new resource
    public ResourceEntity create(ResourceEntity resource) {
        return repo.save(resource);
    }

    // Get all resources
    public List<ResourceEntity> getAll() {
        return repo.findAll();
    }

    // Get a resource by its ID
    public ResourceEntity getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // Get resources by category
    public List<ResourceEntity> getByCategory(String category) {
        return repo.findByCategoryIgnoreCase(category);
    }

    // Update a resource by ID
    public ResourceEntity update(Long id, ResourceEntity resource) {
        resource.setId(id);
        return repo.save(resource);
    }

    // Delete a resource by ID
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
