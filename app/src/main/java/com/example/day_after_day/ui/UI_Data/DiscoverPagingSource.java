package com.example.day_after_day.ui.UI_Data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.PagingState;
import androidx.paging.rxjava3.RxPagingSource;

import com.example.day_after_day.logic.model.Discover;
import com.example.day_after_day.logic.network.api.ApiService;

import java.util.List;

import io.reactivex.rxjava3.core.Single;

public class DiscoverPagingSource extends RxPagingSource<String, Discover.Item> {
    private final ApiService apiService;
    public DiscoverPagingSource(ApiService apiService){
        this.apiService = apiService;
    }

    @NonNull
    @Override
    public Single<LoadResult<String, Discover.Item>> loadSingle(@NonNull LoadParams<String> loadParams) {
        //首次分页key,首次加载使用初始化URL
        String pageUrl = loadParams.getKey()!=null?loadParams.getKey():ApiService.Constants.HOMEPAGE_DISCOVER_URL;
        return apiService.getHomePageDiscover(pageUrl)
                .map(this::toLoadResult)
                .onErrorReturn(LoadResult.Error::new);
    }
    private LoadResult<String,Discover.Item> toLoadResult(Discover discover){
        List<Discover.Item> itemList = discover.getItemList();
        String nextkey = null;
        //如果下一页数据不为空，设置nextkey
        if(!itemList.isEmpty()&&itemList!=null&&discover.getNextPageUrl()!=null&&!discover.getNextPageUrl().isEmpty()){
            nextkey = discover.getNextPageUrl();
        }
        return new LoadResult.Page<>(
                itemList,null,nextkey
        );
    }

    @Nullable
    @Override
    public String getRefreshKey(@NonNull PagingState<String, Discover.Item> pagingState) {
        return "";
    }
}
