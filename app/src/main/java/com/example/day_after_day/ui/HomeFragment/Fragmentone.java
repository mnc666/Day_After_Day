package com.example.day_after_day.ui.HomeFragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.day_after_day.databinding.FragmentFragmentoneBinding;
import com.example.day_after_day.ui.Adapter.ViewPager2Adapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.Arrays;
import java.util.List;


public class Fragmentone extends Fragment {

   private FragmentFragmentoneBinding binding2;
   private ViewPager2 viewPager2;
   private TabLayout layout;

    public Fragmentone() {
        // Required empty public constructor
    }

    public static Fragmentone newInstance(String param1, String param2) {
        Fragmentone fragment = new Fragmentone();

        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
     binding2 = FragmentFragmentoneBinding.inflate(inflater);
        //初始化视图
        initviews();
        setupViewPager();

        return binding2.getRoot();
    }
    private void initviews(){
        viewPager2 = binding2.viewpage;
        layout = binding2.tablayout;
    }

    private void setupViewPager(){
        List<String> categories = Arrays.asList("推荐","发现");
        ViewPager2Adapter adapter = new ViewPager2Adapter(getActivity(),categories);
        viewPager2.setAdapter(adapter);
        new TabLayoutMediator(layout, viewPager2,(tab, position) ->{
            tab.setText(categories.get(position));
        } ).attach();
    }
}