package com.aobakwemakesstuff.worship_repertoire;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class SetListItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "setlist_id", nullable = false)
    private SetList setList;

    @ManyToOne
    @JoinColumn(name = "song_id", nullable = false)
    private Song song;

    @ManyToOne
    @JoinColumn(name = "leader_id", nullable = false)
    private SongLeader songLeader;

    private String keyUsed;

    private Integer orderPosition;

    public SetListItem() {
    }

    
}
