package com.example.day_after_day.ui.User;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.day_after_day.MyApplication;
import com.example.day_after_day.R;
import com.example.day_after_day.databinding.FragmentFragmenttreeBinding;
import com.example.day_after_day.logic.dao.SongDao;


public class Fragmenttree extends Fragment {

   private SongDao dao;
   private FragmentFragmenttreeBinding fragmentFragmenttreeBinding;
    public Fragmenttree() {
        // Required empty public constructor
    }

    public static Fragmenttree newInstance(String param1, String param2) {
        Fragmenttree fragment = new Fragmenttree();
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
        fragmentFragmenttreeBinding = FragmentFragmenttreeBinding.inflate(inflater);
        dao = MyApplication.getMyApplication().getAppDatabase().songDao();
        new Thread(()->{
            int x = dao.getsize();
            String y = "音乐  "+x+" 条";
            new Handler(Looper.getMainLooper()).post(()->{
                fragmentFragmenttreeBinding.collectmusic.setText(y);
            });
        }).start();
        return fragmentFragmenttreeBinding.getRoot();
    }
}