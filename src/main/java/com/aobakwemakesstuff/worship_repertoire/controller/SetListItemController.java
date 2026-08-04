package com.aobakwemakesstuff.worship_repertoire.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aobakwemakesstuff.worship_repertoire.SetList;
import com.aobakwemakesstuff.worship_repertoire.SetListItem;
import com.aobakwemakesstuff.worship_repertoire.Song;
import com.aobakwemakesstuff.worship_repertoire.SongLeader;
import com.aobakwemakesstuff.worship_repertoire.dto.SetListItemRequest;
import com.aobakwemakesstuff.worship_repertoire.repository.SetListItemRepository;
import com.aobakwemakesstuff.worship_repertoire.repository.SetListRepository;
import com.aobakwemakesstuff.worship_repertoire.repository.SongRepository;
import com.aobakwemakesstuff.worship_repertoire.service.SongLeaderService;

@RestController
@RequestMapping("/api/set-list-items")
public class SetListItemController {

    @Autowired
    private SetListItemRepository setListItemRepository;

    @Autowired
    private SongLeaderService songLeaderService;

    @Autowired
    private SetListRepository setListRepository;

    @Autowired
    private SongRepository songRepository;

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
    public SetListItem createSetListItem(@RequestBody SetListItemRequest request) {
       SongLeader songLeader = songLeaderService.findOrCreateByName(request.getSongLeaderName());
       SetList setList = setListRepository.findById(request.getSetListId())
            .orElseThrow(() -> new RuntimeException("SetList not found with id: " + request.getSetListId()));
       Song song = songRepository.findById(request.getSongId())
            .orElseThrow(() -> new RuntimeException("Song not found with id: " + request.getSongId()));

       SetListItem newSetListItem = new SetListItem();
       newSetListItem.setSetList(setList);
       newSetListItem.setSong(song);
       newSetListItem.setSongLeader(songLeader);
       newSetListItem.setKeyUsed(request.getKeyUsed());
       newSetListItem.setOrderPosition(request.getOrderPosition());

       return setListItemRepository.save(newSetListItem);
    }

    @DeleteMapping("/{id}")
    public void deleteSetListItem(@PathVariable Long id) {
        setListItemRepository.deleteById(id);
    }
}
