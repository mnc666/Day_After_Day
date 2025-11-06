package com.example.day_after_day.ui.HomeFragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.paging.PagingData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.day_after_day.R;
import com.example.day_after_day.logic.model.Discover;
import com.example.day_after_day.logic.network.Repository;
import com.example.day_after_day.ui.Adapter.DiscoverAdapter;
import com.example.day_after_day.ui.ViewModel.DiscoverViewModelFactory;
import com.example.day_after_day.ui.ViewModel.Discoverviewmodel;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.schedulers.Schedulers;
import io.reactivex.rxjava3.subscribers.DisposableSubscriber;


public class DiscoverFragment extends Fragment {
   private RecyclerView recyclerView;
   private DiscoverAdapter adapter;
   private Discoverviewmodel viewmodel;

    private static final String ARG_CATE ="category";
    public DiscoverFragment() {
        // Required empty public constructor
    }

    public static DiscoverFragment newInstance(String category) {
        DiscoverFragment fragment = new DiscoverFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CATE,category);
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
        View view = inflater.inflate(R.layout.fragment_discover, container, false);
          initrecycle(view);
        return view;
    }
    public void initrecycle(View view){
        recyclerView = view.findViewById(R.id.recycler_dis);
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState){
        super.onViewCreated(view,savedInstanceState);
        setupViewModel();
        setupRecyview();
        //收集数据
        observePagingData();
    }

    public void setupViewModel(){
        viewmodel = new ViewModelProvider(this, new DiscoverViewModelFactory(new Repository())).get(Discoverviewmodel.class);
    }
    public void setupRecyview(){
        adapter = new DiscoverAdapter(this);
        //瀑布流布局
        StaggeredGridLayoutManager mainLayoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        mainLayoutManager.setGapStrategy(StaggeredGridLayoutManager.GAP_HANDLING_NONE);
        recyclerView.setLayoutManager(mainLayoutManager);
        recyclerView.setAdapter(adapter);
// 添加自定义ItemDecoration，用于设置item之间的间距
        recyclerView.addItemDecoration(new DiscoverAdapter.ItemDecoration(this));
        // 设置固定大小优化，当item大小不变时提升性能
        recyclerView.setHasFixedSize(true);
        // 禁用item动画，避免刷新时的闪烁效果，提升流畅性
        recyclerView.setItemAnimator(null);
    }
    public void observePagingData(){
        Log.d("Main3","数据来了");
        viewmodel.getPagingData()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new DisposableSubscriber<PagingData<Discover.Item>>() {
                    @Override
                    public void onNext(PagingData<Discover.Item> itemPagingData) {
                        adapter.submitData(getLifecycle(),itemPagingData);
                    }

                    @Override
                    public void onError(Throwable t) {
                         //处理错误
                    }

                    @Override
                    public void onComplete() {
                        //完成
                    }
                });
    }
}