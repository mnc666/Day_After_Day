package com.example.day_after_day.logic.dao;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

//指定表名
@Entity(tableName = "SongContent")
public class Song {
    @PrimaryKey(autoGenerate = true) //定义主键，并设置自增
    public int id;

    public String name;
    public String singer;
    public String cover;
    public String url;
    public int order;

    public Song(String name, String singer, String cover, String url, int order) {
        this.name = name;
        this.singer = singer;
        this.cover = cover;
        this.url = url;
        this.order = order;
    }

    public int getOrder() {
        return order;
    }

    public String getUrl() {
        return url;
    }

    public String getCover() {
        return cover;
    }

    public String getSinger() {
        return singer;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}
