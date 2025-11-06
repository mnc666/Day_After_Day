package com.example.day_after_day.ui.Music;

import static com.example.day_after_day.MyApplication.getContext;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.day_after_day.MyApplication;
import com.example.day_after_day.R;
import com.example.day_after_day.databinding.ActivityMuscicBinding;
import com.example.day_after_day.logic.dao.Song;
import com.example.day_after_day.logic.dao.SongDao;
import com.example.day_after_day.logic.model.Music;
import com.example.day_after_day.logic.model.MusicResponse;
import com.example.day_after_day.logic.network.RetrofitClient;
import com.example.day_after_day.logic.network.api.ApiService;
import com.example.day_after_day.ui.Adapter.MusicAadapter;
import com.example.day_after_day.ui.ViewModel.Music_Model;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MuscicActivity extends AppCompatActivity {
  private ActivityMuscicBinding binding;
  private EditText text;
  private ImageButton imageButton;
    private Music_Model viewmodel;
    private MusicAadapter adapter;
    private RecyclerView recyclerView;
    private RecyclerView recyclerView2;
    private LinearLayout linearLayout1;
    private SlidingUpPanelLayout slidingPaneLayout;
    private ImageButton downbt;
    private ImageButton button;
    //当前歌曲序号
    private int ids =0;
    private int id =0;
    private String content = "";
    private String music_url="";
    private MediaPlayer mediaPlayer;
    private Handler progresshandler;
    private boolean isUserseek = false;
    private SeekBar seekBar;
    //数据库
    private SongDao songDao;
    private  String title;
    private boolean falg = true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMuscicBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        intitview();
        setupObservers();
        setonclick();
    }

    public void  intitview(){
        text = binding.text;
        imageButton = binding.imgbt;
        slidingPaneLayout = binding.slidingLayout;
        downbt = binding.down;
        button = binding.play;
        seekBar = binding.seekBar;
        viewmodel = new ViewModelProvider(this).get(Music_Model.class);
        linearLayout1 = binding.linear1;
        recyclerView = binding.recyclerMusic;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView2 = binding.recyclerMusiclist;
        recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MusicAadapter();
        mediaPlayer = new MediaPlayer();
        // 创建Handler，用于在主线程更新UI
        progresshandler = new Handler();
        //获取Dao实例
        songDao = MyApplication.getMyApplication().getAppDatabase().songDao();
    }
    private void  setupObservers(){
        viewmodel.getmusic().observe(this,this::onVideosLoades);
        viewmodel.getisLoading().observe(this,this::onLoadingchange);
        viewmodel.geterro().observe(this,this::onerro);
    }

    private void onVideosLoades(MusicResponse music) {
          Log.d("Main3","返回数据了lll"+music.getData().get(0).getTitle());
       adapter.setMusicList(music,this);
        recyclerView2.setAdapter(adapter);
    }

    private  void onLoadingchange(Boolean isloading){

    }
    private void  onerro(String erromessage){
        if(erromessage!=null){
            Toast.makeText(getContext(),erromessage,Toast.LENGTH_SHORT).show();
        }
    }
    public  void  setonclick(){
        imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //隐藏历史记录
                linearLayout1.setVisibility(View.GONE);
                 content = text.getText().toString();
                ApiService.Constants.MUSIC_URL = RetrofitClient.MUSIC_URL+"?gm="+content+"&num&type=json";
                //调动网络请求
                viewmodel.loadMusic();
            }
        });
        downbt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               //收回滑动窗口
                slidingPaneLayout.setPanelState(SlidingUpPanelLayout.PanelState.COLLAPSED);
            }
        });
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //只查询一次当前音乐索引
                if(falg){
                    new Thread(()->{
                        ids = songDao.getId(title);
                    }).start();
                    falg = false;
                }
                if(mediaPlayer.isPlaying()){
                    mediaPlayer.pause();
                    button.setImageResource(R.drawable.music_playok);
                }else {
                    mediaPlayer.start();
                    button.setImageResource(R.drawable.music_pause);
                }
            }
        });
        binding.next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new Thread(()->{
                    int size = songDao.getsize();
                    ids+=1;
                    int go = ids%size;
                    mediaPlayer.pause();
                    Song song = songDao.getSongid(go);
                    // 回到主线程更新UI
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            binding.singer.setText(song.singer);
                            binding.songTitle.setText(song.name);
                            button.setImageResource(R.drawable.music_playok);
                            Glide.with(getContext()).load(song.cover).into(binding.cover);
                        }
                    });
                    music_url = song.url;
                    setupMediaPlayer();
                }).start();
            }
        });
        binding.last.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new Thread(()->{
                    int size = songDao.getsize();
                    Log.d("Main3","有几条数据了"+size);
                    ids-=1;
                    mediaPlayer.pause();
                    if(ids<0){ids=size;}
                    Song song = songDao.getSongid(ids);
                    // 回到主线程更新UI
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            binding.singer.setText(song.getSinger());
                            binding.songTitle.setText(song.getName());
                            button.setImageResource(R.drawable.music_playok);
                            Glide.with(getContext()).load(song.getCover()).into(binding.cover);
                        }
                    });
                    music_url = song.getUrl();
                    setupMediaPlayer();
                }).start();
            }
        });
    }

    public  void Item(int id){
       id = id;
       slidingPaneLayout.setPanelState(SlidingUpPanelLayout.PanelState.EXPANDED);
       //示例：https://api.icofun.cn/api/migu.php?gm=小孩&n=2&type=json
        ApiService.Constants.MUSIC_URLCONTENT = RetrofitClient.MUSIC_URL+"?gm="+content+"&n="+id+"&type=json";
        ApiService apiService = RetrofitClient.getApiService(RetrofitClient.MUSIC_URL);
        Call<Music> call = apiService.getMusicContent(ApiService.Constants.MUSIC_URLCONTENT);
        call.enqueue(new Callback<Music>() {
            @Override
            public void onResponse(Call<Music> call, Response<Music> response) {
                if(response.isSuccessful()&&response.body()!=null){
                     //传递数据
                    set(response.body());
                }else{
                    Log.d("Main3","没有数据");
                }
            }

            @Override
            public void onFailure(Call<Music> call, Throwable t) {

            }
        });
    }
    public  void  set(Music music){
        //设置封面
        Glide.with(this).load(music.getCover()).into(binding.cover);
        title = music.getTitle();
        binding.singer.setText(music.getSinger());
        binding.songTitle.setText(music.getTitle());
        music_url = music.getMusic_url();
       //将用户听过的歌曲数据数据存储到数据库
        Song song = new Song(music.getTitle(),music.getSinger(),music.getCover(),music_url,id);
        //在子线程进行插入操作
        new Thread(()->{
            songDao.insertSong(song);
        }).start();
       //设置播放器
        setupMediaPlayer();
    }
    public void setupMediaPlayer(){
        try {
            // 2. 重置到初始状态
            mediaPlayer.reset();
            mediaPlayer.setDataSource(music_url);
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
                    binding.seekBar.setMax(mediaPlayer.getDuration());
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
                int current = mediaPlayer.getCurrentPosition();
                //更新进度条进度
                seekBar.setProgress(current);
            }
            //安排下次跟新（100毫秒）
            progresshandler.postDelayed(this,100);
        }
    };
}