package com.aobakwemakesstuff.worship_repertoire.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aobakwemakesstuff.worship_repertoire.SetListItem;
import com.aobakwemakesstuff.worship_repertoire.repository.SetListItemRepository;

@RestController
@RequestMapping("/api/set-list-items")
public class SetListItemController {

    @Autowired
    private SetListItemRepository setListItemRepository;

    @GetMapping
    public List<SetListItem> getAllSetListItems() {
        return setListItemRepository.findAll();
    }

    @GetMapping("/{id}")
    public SetListItem getSetListItemById(@PathVariable Long id) {
        return setListItemRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("SetListItem not found with id: " +id));
    }

    @PostMapping
    public SetListItem createSetListItem(@RequestBody SetListItem setListItem) {
        return setListItemRepository.save(setListItem);
    }

    @DeleteMapping("/{id}")
    public void deleteSetListItem(@PathVariable Long id) {
        setListItemRepository.deleteById(id);
    }
}
