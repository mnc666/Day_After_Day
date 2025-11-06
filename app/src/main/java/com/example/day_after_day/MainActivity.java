package com.example.day_after_day;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.example.day_after_day.databinding.ActivityMainBinding;
import com.example.day_after_day.logic.dao.Song;
import com.example.day_after_day.logic.dao.SongDao;
import com.example.day_after_day.ui.HomeFragment.Fragmentone;
import com.example.day_after_day.ui.User.Fragmenttree;
import com.example.day_after_day.ui.Music.Fragmenttwo;
import com.example.day_after_day.util.InitManger;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    BottomNavigationView btnation;
    private SongDao songDao;
    private ActivityMainBinding activityMainBinding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        activityMainBinding = ActivityMainBinding.inflate(getLayoutInflater());
      //EdgeToEdge.enable(this);
        setContentView(activityMainBinding.getRoot());
        btnation = findViewById(R.id.btnation);
        //设置默认主页
        btnation.setSelectedItemId(R.id.home);
        //设置颜色
        btnation.setItemActiveIndicatorColor(ColorStateList.valueOf(Color.parseColor("#FFE0B2")));
        //初始化操作
        init();
        //首次加载主页
        replaceFragment(new Fragmentone());


        //底部导航栏
        activityMainBinding.btnation.setOnNavigationItemSelectedListener(
                //匿名内部类
                new BottomNavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                        if (item.getItemId() == R.id.home) {
                            replaceFragment(new Fragmentone());
                            return true;
                        } else if (item.getItemId() == R.id.exercise) {
                            replaceFragment(new Fragmenttwo());
                            return true;
                        } else if (item.getItemId() == R.id.user) {
                            replaceFragment(new Fragmenttree());
                            return true;
                        }
                        return true;
                    }
                }
        );
    }
    private boolean replaceFragment(Fragment fragment){
      FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
      fragmentTransaction.replace(R.id.frame,fragment);
      fragmentTransaction.addToBackStack(null);//添加返回栈
        fragmentTransaction.commit();
        return true;
    }
    public void  init(){
        songDao = MyApplication.getMyApplication().getAppDatabase().songDao();
        InitManger initManger = new InitManger(this);
        //检查是否需要执行初始化操作
        if(initManger.needInit()){
            //添加初始化数据库内容
            initSetDatabase();
            //标记初始化了
            initManger.setInitDone();
        }
    }
    public void initSetDatabase(){
        Song song = new Song("小孩","罗森涛",
                "https://d.musicapp.migu.cn/data/oss/resource/00/46/5g/0ebfbdbdc16e4e30923d9e001f134286.webp",
                "http://freetyst.nf.migu.cn/public/product9th/product46/2025/01/0314/2024%E5%B9%B412%E6%9C%8820%E6%97%A511%E7%82%B904%E5%88%86%E5%86%85%E5%AE%B9%E5%87%86%E5%85%A5%E9%9F%B3%E8%A7%86%E9%A2%91%E5%86%85%E5%AE%B9%E4%B8%8A%E7%BA%BF%E6%B5%8B%E8%AF%95423%E9%A6%96497230/%E6%A0%87%E6%B8%85%E9%AB%98%E6%B8%85/MP3_320_16_Stero/69058500055143434.mp3?channelid=02&msisdn=dd1ed0e6-dd15-4cf4-a4a4-f55610dcb282&Tim=1762068056925&Key=3438dfbc027a2d76",2);
        Song song2 = new Song("推开世界的门","杨乃文",
                "https://d.musicapp.migu.cn/data/oss/resource/00/2u/cp/587f1d60362b46778d643d7ab8db35cc.webp",
                "http://freetyst.nf.migu.cn/public/product10th/productB35/2025/01/2520/2024%E5%B9%B411%E6%9C%8828%E6%97%A519%E7%82%B914%E5%88%86%E7%B4%A7%E6%80%A5%E5%86%85%E5%AE%B9%E5%87%86%E5%85%A5%E6%B5%B7%E8%9D%B6%E5%94%B1%E7%89%874%E9%A6%96415386/%E6%A0%87%E6%B8%85%E9%AB%98%E6%B8%85/MP3_320_16_Stero/6005861NA72205741.mp3?channelid=02&msisdn=6de7f842-5ba5-4cc3-820c-8b182c63ddf0&Tim=1762068607991&Key=66200c6447b0af27",2);
        Song song3 = new Song("此生不换","en",
                "https://d.musicapp.migu.cn/data/oss/resource/00/35/6c/d9ac079a82b844a8904cd94e3f1230da.webp",
                "http://freetyst.nf.migu.cn/public/product9th/product46/2023/12/1921/2023%E5%B9%B412%E6%9C%8819%E6%97%A520%E7%82%B912%E5%88%86%E5%86%85%E5%AE%B9%E5%87%86%E5%85%A5%E5%8D%8E%E7%BA%B31%E9%A6%96215223/%E6%A0%87%E6%B8%85%E9%AB%98%E6%B8%85/MP3_320_16_Stero/6005753CDP9214139.mp3?channelid=02&msisdn=758e6b99-87fd-4c8e-8756-46d612469a21&Tim=1762068930894&Key=e02c93a8606c1b0b",2);
        Song song4 = new Song("我爱你但是我要回家","无面小生",
                "https://d.musicapp.migu.cn/data/oss/resource/00/4s/jj/30e80d3b32fe48b7bd20dae3fbf9b3cd.webp",
                "http://freetyst.nf.migu.cn/public/product9th/product47/2025/03/1111/2025%E5%B9%B403%E6%9C%8810%E6%97%A514%E7%82%B948%E5%88%86%E5%86%85%E5%AE%B9%E5%87%86%E5%85%A5%E5%8D%8E%E7%BA%B32%E9%A6%96815496/%E6%A0%87%E6%B8%85%E9%AB%98%E6%B8%85/MP3_320_16_Stero/6005753N7GB112901.mp3?channelid=02&msisdn=98fcf0c6-c500-4cdb-a78a-8dcec8a06709&Tim=1762069065857&Key=0e60a50021f62776",3);
        Song song5 = new Song("风催雨(DJlucky小阳版)","戚戚",
                "https://d.musicapp.migu.cn/data/oss/resource/00/4d/h5/58d3e9b197064939b04b65e3f0bf613f.webp",
                "http://freetyst.nf.migu.cn/public/product9th/product46/2024/12/0711/2024%E5%B9%B412%E6%9C%8803%E6%97%A511%E7%82%B940%E5%88%86%E7%B4%A7%E6%80%A5%E5%86%85%E5%AE%B9%E5%87%86%E5%85%A5%E8%AE%AF%E9%A3%9E%E8%B6%85%E8%84%911%E9%A6%96015158/%E6%A0%87%E6%B8%85%E9%AB%98%E6%B8%85/MP3_320_16_Stero/69929401533115820.mp3?channelid=02&msisdn=02516a49-d5f9-4dc8-a124-d90161ba9daf&Tim=1762069317186&Key=f57a4e428028a694",3);

        List<Song> songs = new ArrayList<>();
        songs.add(song);
        songs.add(song2);
        songs.add(song3);
        songs.add(song4);
        songs.add(song5);
        //在子线程进行插入操作
        new Thread(()->{
            songDao.insertSong(songs);
        }).start();
    }
}