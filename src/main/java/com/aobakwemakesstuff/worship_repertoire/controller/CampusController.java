package com.aobakwemakesstuff.worship_repertoire.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aobakwemakesstuff.worship_repertoire.Campus;
import com.aobakwemakesstuff.worship_repertoire.repository.CampusRepository;

@RestController
@RequestMapping("/api/campuses")
public class CampusController {

    @Autowired
    private CampusRepository campusRepository;

    @GetMapping
    public List<Campus> getAllCampuses() {
        return campusRepository.findAll();
    }

    @GetMapping("/{id}")
    public Campus getCampusById(@PathVariable Long id) {
        return campusRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Campus not found with id: " +id));
    }

    @PostMapping
    public Campus createCampus(@RequestBody Campus campus) {
        return campusRepository.save(campus);
    }

    @DeleteMapping("/{id}")
    public void deleteCampus(@PathVariable Long id) {
        campusRepository.deleteById(id);
    }
}
