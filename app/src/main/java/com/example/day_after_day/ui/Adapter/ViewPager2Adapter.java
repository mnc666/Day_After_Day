package com.example.day_after_day.ui.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.day_after_day.ui.Music.CustomFragment;
import com.example.day_after_day.ui.Music.TaskFragment;
import com.example.day_after_day.ui.HomeFragment.DiscoverFragment;
import com.example.day_after_day.ui.HomeFragment.VideoListFragment;

import java.util.List;

public class ViewPager2Adapter extends FragmentStateAdapter {
    private List<String> categories;
  //  private List<List<ApiResponse.VideoData>> tabVideoData;

    public ViewPager2Adapter(@NonNull FragmentActivity fragmentActivity,
                             List<String> tabTitles) {
        super(fragmentActivity);
        this.categories = tabTitles;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if(categories.get(position)=="歌曲"){
           return TaskFragment.newInstance(categories.get(position));
        }else if(categories.get(position)=="进度"){
           return CustomFragment.newInstance(categories.get(position));
        }
        if(position==0){
            return VideoListFragment.newInstance(categories.get(position));
        }else if(position ==1){
            return DiscoverFragment.newInstance(categories.get(position));
        }
        return VideoListFragment.newInstance(categories.get(position));
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }
}
