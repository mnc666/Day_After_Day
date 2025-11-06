package com.example.day_after_day.ui.Music;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;

import com.example.day_after_day.R;
import com.example.day_after_day.ui.ViewModel.TimeViewModel;

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;

public class MusicService extends Service {
    private final IBinder binder = new MusicBinder();
    private MediaPlayer mediaPlayer;
    private float currentProgress =0f;
    private float start =0f;
    //当前歌曲
    private String currentSong = "";
    //记录是否播放
    private boolean isPlaying = false;
    private TimeViewModel timeViewModel;
    private FragmentActivity activity;
    private Instant startTime; //Instant 是现代 Java 时间处理的核心类之一，特别适合需要精确时间点记录的场景。
    private long accumulatedMillis = 0;
    public MusicService() {
    }
    public class MusicBinder extends Binder{
        public MusicService getService(){
            return MusicService.this;
        }
    }
    public void setTimeviewmodel(TimeViewModel timeViewModel){
        this.timeViewModel = timeViewModel;
    }
    public void setFragmentActivity(FragmentActivity activity){
        this.activity = activity;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }
    @Override
    public void onCreate() {
        super.onCreate();
        mediaPlayer = new MediaPlayer();
    }

    //记录时间的方法
    public void run(){
        timeViewModel.getDrawok().observe(activity, new Observer<Boolean>() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onChanged(Boolean aBoolean) {
                if(aBoolean){
                    startTime = Instant.now();
                }else {
                    Instant endTime  = Instant.now();
                    try{
                        // 计算时间间隔（毫秒）
                        float time = Duration.between(startTime,endTime).toMillis();
                        float time2 =  timeViewModel.getTotal().getValue()+time;
                        timeViewModel.setTotal(time2);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            }
        });

    }


    // 开始播放并计时
    public void playMusic(String songPath, String songName) {
        try {
            if (isPlaying) {
                stopTiming(); // 停止当前计时
            }

            mediaPlayer.reset();
            mediaPlayer.setDataSource(songPath);
            mediaPlayer.prepare();
            mediaPlayer.start();

            currentSong = songName;
            startTiming(); // 开始新计时

            isPlaying = true;

        } catch (IOException e) {
            Log.e("Main3", "播放音乐失败", e);
        }
    }

    // 暂停播放
    public void pauseMusic() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            stopTiming();
            isPlaying = false;
        }
    }

    // 开始计时
    @SuppressLint("SuspiciousIndentation")
    private void startTiming() {
        //系统计时
      start = System.currentTimeMillis();
        Log.d("Main3", "开始计时: " + currentProgress);
    }

    // 停止计时并累计播放时间
    private void stopTiming() {
        currentProgress =  System.currentTimeMillis();
    }

    // 获取当前播放状态
    public boolean isPlaying() {
        return isPlaying;
    }

    // 获取当前歌曲名称
    public String getCurrentSong() {
        return currentSong;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            stopTiming();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
    public int getCurrentProgress(){return getCurrentProgress();}
    public MediaPlayer getMediaPlayer(){return mediaPlayer;}
}