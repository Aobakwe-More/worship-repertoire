package com.aobakwemakesstuff.worship_repertoire.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aobakwemakesstuff.worship_repertoire.Song;
import com.aobakwemakesstuff.worship_repertoire.repository.SetListItemRepository;
import com.aobakwemakesstuff.worship_repertoire.repository.SongFrequencyProjection;
import com.aobakwemakesstuff.worship_repertoire.repository.SongRepository;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private SetListItemRepository setListItemRepository;

    @Autowired
    private SongRepository songRepository;

    @GetMapping("/song-frequency")
    public List<SongFrequencyProjection> getSongFrequency(
        @RequestParam(defaultValue = "90") int days) {
            LocalDate startDate =  LocalDate.now().minusDays(days);
            return setListItemRepository.findSongFrequencySince(startDate);
        }

    @GetMapping("/not-played-recently")
    public List<Song> getSongsNotRecentlyPlayed(
        @RequestParam(defaultValue = "90") int days) {
            LocalDate startDate =  LocalDate.now().minusDays(days);
            return songRepository.findSongsNotPlayedSince(startDate);
        }
}
