package com.aobakwemakesstuff.worship_repertoire.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aobakwemakesstuff.worship_repertoire.Song;

public interface SongRepository extends JpaRepository<Song, Long> {
}
