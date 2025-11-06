package com.example.day_after_day.ui.Music;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;

import com.example.day_after_day.MyApplication;
import com.example.day_after_day.R;
import com.example.day_after_day.databinding.FragmentFragmenttwoBinding;
import com.example.day_after_day.logic.dao.Song;
import com.example.day_after_day.logic.dao.SongDao;
import com.example.day_after_day.ui.Adapter.ViewPager2Adapter;
import com.example.day_after_day.ui.ViewModel.SongViewModel;
import com.example.day_after_day.ui.ViewModel.TimeViewModel;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;


public class Fragmenttwo extends Fragment {

    private FragmentFragmenttwoBinding binding;
    private ViewPager2 viewPager2;
    private TabLayout layout;
    private ImageButton imageView;

    private SongDao songDao;
    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private Handler progresshandler;

    private  boolean isUserseek = false;

    private SongViewModel songViewModel;
    private TextView title;
    private  TextView singer;

    private Song song;
    private TimeViewModel timeViewModel;
    //当前播放进度
    private int current;
    private MusicService musicService;
    private boolean isBound = false;
    private String music_url="";
    private String music_name="";



    public Fragmenttwo() {
        // Required empty public constructor
    }

    public static Fragmenttwo newInstance(String param1, String param2) {
        Fragmenttwo fragment = new Fragmenttwo();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
         binding = FragmentFragmenttwoBinding.inflate(inflater);
         //动态设置属性
       // setupcontrol();
        //初始化视图
        initview();
        setupViewPager();
        setsearch();
        //设置监听
        setOnclick();
        return binding.getRoot();
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        //设置观察者
        setupViewModel();
    }
    public void  initview(){
        viewPager2 = binding.viewpagetwo;
        layout = binding.tablayouttwo;
        imageView =binding.search;
        title = binding.songName;
        singer = binding.songSinger;
        songDao = MyApplication.getMyApplication().getAppDatabase().songDao();
      //  mediaPlayer = new MediaPlayer();
        seekBar = binding.seekbar;
        progresshandler = new Handler();
        songViewModel = new ViewModelProvider(requireActivity()).get(SongViewModel.class);
        timeViewModel = new ViewModelProvider(requireActivity()).get(TimeViewModel.class);
         song = new Song("小孩","罗森涛",
                "https://d.musicapp.migu.cn/data/oss/resource/00/46/5g/0ebfbdbdc16e4e30923d9e001f134286.webp",
                "http://freetyst.nf.migu.cn/public/product9th/product46/2025/01/0314/2024%E5%B9%B412%E6%9C%8820%E6%97%A511%E7%82%B904%E5%88%86%E5%86%85%E5%AE%B9%E5%87%86%E5%85%A5%E9%9F%B3%E8%A7%86%E9%A2%91%E5%86%85%E5%AE%B9%E4%B8%8A%E7%BA%BF%E6%B5%8B%E8%AF%95423%E9%A6%96497230/%E6%A0%87%E6%B8%85%E9%AB%98%E6%B8%85/MP3_320_16_Stero/69058500055143434.mp3?channelid=02&msisdn=dd1ed0e6-dd15-4cf4-a4a4-f55610dcb282&Tim=1762068056925&Key=3438dfbc027a2d76",2);
         title.setText(song.getName());
         singer.setText(song.getSinger());
         music_url =song.getUrl();
         music_name = song.getName();
         if(isBound){
             setupMediaPlayer(song.getUrl());
         }
      //  musicService.playMusic(song.getUrl(),song.getName());
    }
    public void setsearch(){
       imageView.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {
               startActivity(new Intent(getContext(),MuscicActivity.class));
           }
       });
    }

    public void  setupViewPager(){
        List<String> categories = Arrays.asList("歌曲","进度");
        ViewPager2Adapter adapter = new ViewPager2Adapter(getActivity(),categories);
        viewPager2.setAdapter(adapter);
        new TabLayoutMediator(layout,viewPager2,(tab,position) -> {
            tab.setText(categories.get(position));
        }).attach();
    }
    public void  setOnclick(){
        binding.playSong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(mediaPlayer.isPlaying()){
               //    mediaPlayer.pause();
                    if(isBound){
                        mediaPlayer.pause();
                        //标记是否播放音乐
                        timeViewModel.setDrawok(false);
                    }
                   binding.playSong.setImageResource(R.drawable.music_playok);
                }else{
                    if(isBound){
                        mediaPlayer.start();
                       // musicService.playMusic(music_url,music_name);
                    }
                    //mediaPlayer.start();
                    timeViewModel.setDrawok(true);
                    binding.playSong.setImageResource(R.drawable.music_pause);
                }
            }
        });
    }

    public void setData(Song song){
        Log.d("Main3","数据来了songviewmodel开始设置数据");
                if(song!=null) {
                    music_name = song.getName();
                    music_url = song.getUrl();
                        if(isBound){
                            setupMediaPlayer(song.getUrl());
                          //  musicService.playMusic(music_url,music_name);
                        }
                        title.setText(song.getName());
                        singer.setText(song.getSinger());
                         timeViewModel.setDrawok(false);
                        binding.playSong.setImageResource(R.drawable.music_playok);
                }
    }


    public void setupMediaPlayer(String url){
        try {
            // 2. 重置到初始状态
            mediaPlayer.reset();
                mediaPlayer.setDataSource(url);
                //设置音频类型为音乐类型
                AudioAttributes attributes = new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)        // 使用场景：媒体播放
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC) // 内容类型：音乐
                        .build();
                mediaPlayer.setAudioAttributes(attributes);
                mediaPlayer.prepareAsync();//异步准备
            //mediaplayer完成异步后，获取音频时长给seekbar
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mediaPlayer) {
                    seekBar.setMax(mediaPlayer.getDuration());
                    timeViewModel.setTime(mediaPlayer.getDuration());
                    Log.d("Main3","时间为"+timeViewModel.getTime());
                    //更新seekbar
                    startProgressUpdate();
                }
            });
        }catch (IOException e){
            e.printStackTrace();
        }
        //设置进度条的相关功能
        setUpSeekBar();

    }

    public void startProgressUpdate(){
        //每100毫秒执行一次更新任务
        progresshandler.postDelayed(updateProgress,100);
    }
    //设置进度条相关的功能
    public void  setUpSeekBar(){
        //设置seekBar拖到监听器
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            //改变进度改变时回调
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
               if (!mediaPlayer.isPlaying()){
                   if(isBound){
                       musicService.playMusic(music_url,music_name);
                       timeViewModel.setDrawok(true);
                   }
                   mediaPlayer.seekTo(seekBar.getProgress());
                   binding.playSong.setImageResource(R.drawable.music_pause);
               }
            }
            //开始拖动进度时回调
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                //标记用户正字拖动进度条
                isUserseek = true;
            }
            //停止拖动进度条时回调
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                isUserseek = false;
                //将进度条跳转到用户选择的进度
                if(mediaPlayer!=null){
                    mediaPlayer.seekTo(seekBar.getProgress());
                }
            }
        });
    }
    //更新进度的任务，定期检查播放位置并更新UI
    private  Runnable updateProgress = new Runnable() {
        @Override
        public void run() {
            if (mediaPlayer!=null&& mediaPlayer.isPlaying()&&!
                    isUserseek){
                //获取当前播放位置
                current = mediaPlayer.getCurrentPosition();
                //设置当前时间
                timeViewModel.setDrawcurrent(current);
                //更新进度条进度
                seekBar.setProgress(current);
                //播放完音乐，切换图标
            }
            if(current==mediaPlayer.getDuration()){
                binding.playSong.setImageResource(R.drawable.music_playok);
                timeViewModel.setDrawok(false);
            }
            //安排下次跟新（100毫秒）
            progresshandler.postDelayed(this,100);
        }
    };

    public void setupViewModel(){
        Log.d("Main3", "setupViewModel被调用");
            songViewModel.get().observe(getViewLifecycleOwner(),this::setData);
    }
    // Service连接
    private ServiceConnection serviceConnection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            MusicService.MusicBinder binder = (MusicService.MusicBinder) service;
            musicService = binder.getService();
            isBound = true;
           mediaPlayer = musicService.getMediaPlayer();
            musicService.setFragmentActivity(requireActivity());
           musicService.setTimeviewmodel(timeViewModel);
           musicService.run();
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            isBound = false;
        }
    };

    @Override
    public void onStart() {
        super.onStart();
        // 绑定Service
        Intent intent = new Intent(getActivity(), MusicService.class);
        getActivity().bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (isBound) {
            getActivity().unbindService(serviceConnection);
            isBound = false;
        }
    }


    /*
    private void setupcontrol(){
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                binding.view.setRotationSpeed(5000);//变慢
            }
        },5000);
    }*/
}