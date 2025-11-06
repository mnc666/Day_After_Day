package com.example.day_after_day.logic.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface SongDao {
    @Insert
    void insertSong(Song song); //插入单条歌曲信息
    @Insert
    void insertSong(List<Song> songs);

    @Update
    void updateSong(Song song);
    @Delete
    void deleteSong(Song song);
    @Query("select * from SongContent")//查询所有歌曲
    List<Song> getAllSongers();
    @Query("select * from SongContent where id = :id")//查询歌曲
    Song getSongid(int id);
    @Query("select id from SongContent where name = :name")
    int getId(String name);
    @Query("select MAX(id) from SongContent")
    int getsize();

    @Query("select * from SongContent where `order` = :songid")//根据歌曲序号查询歌曲
    Song getSongbyid(int songid);
}
