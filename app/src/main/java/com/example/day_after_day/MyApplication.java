package com.example.day_after_day;

import android.app.Application;
import android.content.Context;

import androidx.room.Room;

import com.example.day_after_day.logic.dao.AppDatabase;

public class MyApplication extends Application {
    private static Context context;
    private static MyApplication myApplication;
    public static int total =0;
    private AppDatabase appDatabase;//单列模式初始化数据库，避免多次实例化
    @Override
    public void onCreate(){
        super.onCreate();
        context = getApplicationContext();
        myApplication =this;
        //构建room库实例
        appDatabase = Room.databaseBuilder(getApplicationContext(),AppDatabase.class,"songdata").build();
    }
    public static MyApplication getMyApplication(){return myApplication;}
    public static Context getContext(){
        return context;
    }
    public AppDatabase getAppDatabase(){return appDatabase;}
}
