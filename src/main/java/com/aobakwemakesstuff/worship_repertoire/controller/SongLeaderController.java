package com.aobakwemakesstuff.worship_repertoire.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.aobakwemakesstuff.worship_repertoire.SongLeader;
import com.aobakwemakesstuff.worship_repertoire.repository.SongLeaderRepository;

@RestController
@RequestMapping("/api/song-leaders")
public class SongLeaderController {

    @Autowired
    private SongLeaderRepository songLeaderRepository;

    @GetMapping
    public List<SongLeader> getAllSongLeaders() {
        return songLeaderRepository.findAll();
    }

    @GetMapping("/{id}")
    public SongLeader getSongLeaderById(@PathVariable Long id) {
        return songLeaderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("SongLeader not found with id: " +id));
    }

    @PostMapping
    public SongLeader createSongLeader(@RequestBody SongLeader songLeader) {
        return songLeaderRepository.save(songLeader);
    }

    @DeleteMapping("/{id}")
    public void deleteSongLeader(@PathVariable Long id) {
        songLeaderRepository.deleteById(id);
    }
}
