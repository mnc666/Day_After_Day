package com.example.day_after_day.ui.Music;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.day_after_day.MyApplication;
import com.example.day_after_day.databinding.FragmentTaskBinding;
import com.example.day_after_day.logic.dao.Song;
import com.example.day_after_day.logic.dao.SongDao;
import com.example.day_after_day.ui.Adapter.SongAdapter;
import com.example.day_after_day.ui.ViewModel.SongViewModel;
import com.example.day_after_day.ui.ViewModel.TimeViewModel;

import java.util.List;


public class TaskFragment extends Fragment {
    private FragmentTaskBinding taskBinding;
    private SongAdapter songAdapter;
    private SongViewModel songViewModel;
    private List<Song> songList;
    private SongDao songDao;
    private RecyclerView recyclerView;
    private TimeViewModel timeViewModel;

    public TaskFragment() {
        // Required empty public constructor
    }


    public static TaskFragment newInstance(String param1) {
        TaskFragment fragment = new TaskFragment();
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
        taskBinding = FragmentTaskBinding.inflate(inflater);
        init();
        return taskBinding.getRoot();
    }
    public void init(){
        songDao = MyApplication.getMyApplication().getAppDatabase().songDao();
        songViewModel = new ViewModelProvider(requireActivity()).get(SongViewModel.class);
        recyclerView = taskBinding.songRecyview;
        timeViewModel = new ViewModelProvider(requireActivity()).get(TimeViewModel.class);
        //设置数据
        setData();
    }
    public void setData(){
        new Thread(()->{
            songList = songDao.getAllSongers();
            songAdapter = new SongAdapter(songList,songViewModel);
            new Handler(Looper.getMainLooper()).post(()->{
                recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
                recyclerView.setAdapter(songAdapter);
                //设置item宽度为屏幕宽度
                recyclerView.setItemViewCacheSize(3);
                recyclerView.setHasFixedSize(true);
            });
            // 使用 LinearSnapHelper 实现居中吸附
            PagerSnapHelper snapHelper = new PagerSnapHelper();
            snapHelper.attachToRecyclerView(recyclerView);
            //添加滚动监听
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                    //滑动停止时，获取
                    updatePageIndicator();
                }

                @Override
                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                }
            });
            //初始化页面指示器
            updatePageIndicator();

        }).start();
    }
    private void updatePageIndicator(){
        //获取当前子项
        int currentposition = getCurrentItemPosition();
        if(currentposition>=0){
            timeViewModel.setItem(currentposition);
        }
        if(currentposition<0){
            currentposition = timeViewModel.getItem();
        }
        Song song = songList.get(currentposition);
        songViewModel.setViewModel(song);

    }
    private int getCurrentItemPosition(){
        LinearLayoutManager layoutManager =  (LinearLayoutManager) recyclerView.getLayoutManager();
        if(layoutManager!=null){
            return layoutManager.findFirstVisibleItemPosition();
        }
        return 0;
    }
}