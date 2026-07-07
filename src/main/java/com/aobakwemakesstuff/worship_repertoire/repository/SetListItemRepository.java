package com.aobakwemakesstuff.worship_repertoire.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.aobakwemakesstuff.worship_repertoire.SetListItem;

public interface SetListItemRepository extends JpaRepository<SetListItem, Long> {

    @Query("SELECT si.song.name AS songName, COUNT(si) AS playCount " +
        "FROM SetListItem si " +
        "WHERE si.setList.serviceDate >= :startDate " +
        "GROUP BY si.song.name " +
        "ORDER BY COUNT(si) DESC")
    List<SongFrequencyProjection> findSongFrequencySince(@Param("startDate") LocalDate startDate); 
    
}
