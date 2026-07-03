package com.aobakwemakesstuff.worship_repertoire.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aobakwemakesstuff.worship_repertoire.ServiceType;
import com.aobakwemakesstuff.worship_repertoire.repository.ServiceTypeRepository;

@RestController
@RequestMapping("/api/service-types")
public class ServiceTypeController {

    @Autowired
    private ServiceTypeRepository serviceTypeRepository;

    @GetMapping
    public List<ServiceType> getAllServiceTypes() {
        return serviceTypeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ServiceType getServiceTypeById(@PathVariable Long id) {
        return serviceTypeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("ServiceType not found with id: " +id));
    }

    @PostMapping
    public ServiceType createServiceType(@RequestBody ServiceType serviceType) {
        return serviceTypeRepository.save(serviceType);
    }

    @DeleteMapping("/{id}")
    public void deleteServiceType(@PathVariable Long id) {
        serviceTypeRepository.deleteById(id);
    }
}
