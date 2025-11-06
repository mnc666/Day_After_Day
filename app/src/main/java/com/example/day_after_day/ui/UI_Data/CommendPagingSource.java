package com.example.day_after_day.ui.UI_Data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.PagingState;
import androidx.paging.rxjava3.RxPagingSource;


import com.example.day_after_day.logic.model.ApiResponse;
import com.example.day_after_day.logic.network.api.ApiService;

import java.util.List;


import io.reactivex.rxjava3.core.Single;

public class CommendPagingSource extends RxPagingSource<String, ApiResponse.ItemList> {
    private final ApiService apiService;
    public  CommendPagingSource(ApiService apiService){
        this.apiService = apiService;
    }
    @NonNull
    @Override
    public Single<LoadResult<String, ApiResponse.ItemList>> loadSingle(@NonNull LoadParams<String> loadParams) {
        //首次分页key,首次加载使用初始化URL
        String pageUrl = loadParams.getKey()!=null?loadParams.getKey():ApiService.Constants.HOMEPAGE_RECOMMEND_URL;
        return apiService.getHomePageRecommend(pageUrl)
                .map(this::toLoadResult)
                .onErrorReturn(LoadResult.Error::new);


    }
    private LoadResult<String,  ApiResponse.ItemList> toLoadResult(ApiResponse response) {
        List< ApiResponse.ItemList> items = response.getItemList();
        String nextKey = null;

        // 如果有下一页且数据不为空，设置nextKey
        if (items != null && !items.isEmpty() && response.getNextPageUrl() != null && !response.getNextPageUrl().isEmpty()) {
            nextKey = response.getNextPageUrl();
        }

        return new LoadResult.Page<>(
                items,
                null,  // 只有向前分页，所以prevKey为null
                nextKey
        );
    }

    @Nullable
    @Override
    public String getRefreshKey(@NonNull PagingState<String, ApiResponse.ItemList> pagingState) {
        return "";
    }
}
