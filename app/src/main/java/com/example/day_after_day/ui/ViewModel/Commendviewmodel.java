package com.example.day_after_day.ui.ViewModel;

import androidx.lifecycle.ViewModel;
import androidx.paging.PagingData;

import com.example.day_after_day.logic.model.ApiResponse;
import com.example.day_after_day.logic.network.Repository;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;

import io.reactivex.rxjava3.core.Flowable;

public class Commendviewmodel extends ViewModel {
    private final Repository repository;
    private final Flowable<PagingData<ApiResponse.ItemList>> pagingDataFlowable;
    public final List<ApiResponse.ItemList> datalist =new ArrayList<>();

    public Commendviewmodel(Repository repository){
        this.repository = repository;
        this.pagingDataFlowable = repository.getHomePageRecommendPagingData();//无缓存
    }
    public  Flowable<PagingData<ApiResponse.ItemList>> getPagingData(){
        return pagingDataFlowable;
    }
}
