package com.example.day_after_day.logic.model;

public class Music {
    private int code;
    private  String title;
    private  String singer;
    private String cover;
    private  String music_url;

    public Music(int code, String title, String singer, String cover, String music_url) {
        this.code = code;
        this.title = title;
        this.singer = singer;
        this.cover = cover;
        this.music_url = music_url;
    }

    public int getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSinger() {
        return singer;
    }

    public String getCover() {
        return cover;
    }

    public String getMusic_url() {
        return music_url;
    }
}
