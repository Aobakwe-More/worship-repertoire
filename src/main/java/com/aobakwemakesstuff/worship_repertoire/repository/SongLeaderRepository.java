package com.aobakwemakesstuff.worship_repertoire.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aobakwemakesstuff.worship_repertoire.SongLeader;

public interface SongLeaderRepository extends JpaRepository<SongLeader, Long> {

    Optional<SongLeader> findByName(String name);
}
