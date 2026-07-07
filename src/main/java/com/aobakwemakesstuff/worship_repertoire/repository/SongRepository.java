package com.aobakwemakesstuff.worship_repertoire.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.aobakwemakesstuff.worship_repertoire.Song;

public interface SongRepository extends JpaRepository<Song, Long> {

    @Query("SELECT s FROM Song s WHERE s.id NOT IN " +
       "(SELECT si.song.id FROM SetListItem si WHERE si.setList.serviceDate >= :startDate)")
    List<Song> findSongsNotPlayedSince(@Param("startDate") LocalDate startDate);
}
