package com.aobakwemakesstuff.worship_repertoire.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aobakwemakesstuff.worship_repertoire.SongLeader;
import com.aobakwemakesstuff.worship_repertoire.repository.SongLeaderRepository;

@Service
public class SongLeaderService {

    @Autowired
    private SongLeaderRepository songLeaderRepository;

    public SongLeader findOrCreateByName(String name) {
       Optional<SongLeader> existing = songLeaderRepository.findByName(name);
       if (existing.isPresent()) {
        return existing.get();
       }
       SongLeader newLeader = new SongLeader();
       newLeader.setName(name);
       return songLeaderRepository.save(newLeader);
    }
}
