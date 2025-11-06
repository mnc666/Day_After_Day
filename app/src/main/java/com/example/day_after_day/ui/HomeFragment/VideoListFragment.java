package com.example.day_after_day.ui.HomeFragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.PagingData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.day_after_day.R;
import com.example.day_after_day.logic.model.ApiResponse;
import com.example.day_after_day.logic.model.Music;
import com.example.day_after_day.logic.network.Repository;
import com.example.day_after_day.ui.Adapter.CommendAdapter;
import com.example.day_after_day.ui.Adapter.MusicAadapter;
import com.example.day_after_day.ui.ViewModel.CommendViewModelFactory;
import com.example.day_after_day.ui.ViewModel.Commendviewmodel;
import com.example.day_after_day.ui.ViewModel.Music_Model;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.schedulers.Schedulers;
import io.reactivex.rxjava3.subscribers.DisposableSubscriber;

public class VideoListFragment extends Fragment {
    private static final String ARG_VIDEO_LIST = "video_list";

    private static final String ARG_CATE ="category";

    private RecyclerView recyclerView;


    private CommendAdapter commendadapter;
    private Commendviewmodel commendviewmodel;

    private List<String> tabTitles = new ArrayList<>();
    private List<List<ApiResponse.VideoData>> tabvideodata = new ArrayList<>();
    public static VideoListFragment newInstance(String category) {
        VideoListFragment fragment = new VideoListFragment();
        Bundle args = new Bundle();
       args.putString(ARG_CATE,category);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_video_list, container, false);
        initRecyclerView(view);
        return view;
    }
    @Override
    public void onViewCreated(@NonNull View view,@Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);
        setupViewModel();
        setupRecyview();
        observePagingData();

    }

    private void observePagingData() {
        commendviewmodel.getPagingData()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new DisposableSubscriber<PagingData<ApiResponse.ItemList>>() {
                    @Override
                    public void onNext(PagingData<ApiResponse.ItemList> pagingData) {
                        commendadapter.submitData(getLifecycle(), pagingData);
                    }

                    @Override
                    public void onError(Throwable t) {
                        // 处理错误
                    }

                    @Override
                    public void onComplete() {
                        // 完成处理
                    }
                });
    }

    private void initRecyclerView(View view) {
        recyclerView = view.findViewById(R.id.recycler_view);
    }
    public void setupViewModel(){
        commendviewmodel = new ViewModelProvider(this,new CommendViewModelFactory(new Repository())).get(Commendviewmodel.class);
      //  Log.d("Main3","返回数据了");
    }
    public void setupRecyview(){
         commendadapter = new CommendAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(commendadapter);

    }
}