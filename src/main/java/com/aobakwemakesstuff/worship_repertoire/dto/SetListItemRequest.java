package com.aobakwemakesstuff.worship_repertoire.dto;

public class SetListItemRequest {

    private Long setListId;
    private Long songId;
    private String songLeaderName;
    private String keyUsed;
    private Integer orderPosition;
    
    public SetListItemRequest() {
    }

    public Long getSetListId() {
        return setListId;
    }

    public void setSetListId(Long setListId) {
        this.setListId = setListId;
    }

    public Long getSongId() {
        return songId;
    }

    public void setSongId(Long songId) {
        this.songId = songId;
    }

    public String getSongLeaderName() {
        return songLeaderName;
    }

    public void setSongLeaderName(String songLeaderName) {
        this.songLeaderName = songLeaderName;
    }

    public String getKeyUsed() {
        return keyUsed;
    }

    public void setKeyUsed(String keyUsed) {
        this.keyUsed = keyUsed;
    }

    public Integer getOrderPosition() {
        return orderPosition;
    }

    public void setOrderPosition(Integer orderPosition) {
        this.orderPosition = orderPosition;
    }

    
}
