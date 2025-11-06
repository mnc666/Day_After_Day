package com.example.day_after_day.ui.ViewModel;

import androidx.lifecycle.ViewModel;
import androidx.paging.PagingData;

import com.example.day_after_day.logic.model.Discover;
import com.example.day_after_day.logic.network.Repository;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.rxjava3.core.Flowable;

public class Discoverviewmodel extends ViewModel {
    private final Repository repository;
    private final Flowable<PagingData<Discover.Item>> pagingDataFlowable;
    private final List<Discover.Item> datalist = new ArrayList<>();

    public Discoverviewmodel(Repository repository){
        this.repository = repository;
        this.pagingDataFlowable = repository.getHomePageDiscoverPagingData();//无缓存
    }
    public Flowable<PagingData<Discover.Item>> getPagingData(){
        return pagingDataFlowable;
    }
}
