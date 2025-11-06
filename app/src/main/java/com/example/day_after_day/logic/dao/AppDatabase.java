package com.example.day_after_day.logic.dao;

import androidx.room.Database;
import androidx.room.RoomDatabase;
@Database(entities = {Song.class},version =1,exportSchema = false)
//实体类，版本，是否导出数据库架构信息到文件，日常开发可设置为false
public abstract class AppDatabase extends RoomDatabase {
    public abstract SongDao songDao(); //提供获取songDao的获取方法
}
