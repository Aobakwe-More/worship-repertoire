package com.aobakwemakesstuff.worship_repertoire.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aobakwemakesstuff.worship_repertoire.SetList;
import com.aobakwemakesstuff.worship_repertoire.repository.SetListRepository;

@RestController
@RequestMapping("/api/set-lists")
public class SetListController {

    @Autowired
    private SetListRepository setListRepository;

    @GetMapping
    public List<SetList> getAllSetLists() {
        return setListRepository.findAll();
    }

    @GetMapping("/{id}")
    public SetList getSetListById(@PathVariable Long id) {
        return setListRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("SetList not found with id: " +id));
    }

    @PostMapping
    public SetList createSetList(@RequestBody SetList setList) {
        return setListRepository.save(setList);
    }

    @DeleteMapping("/{id}")
    public void deleteSetList(@PathVariable Long id) {
        setListRepository.deleteById(id);
    }
}
