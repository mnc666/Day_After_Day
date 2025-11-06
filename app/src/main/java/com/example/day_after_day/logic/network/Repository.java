package com.example.day_after_day.logic.network;

import android.telecom.InCallService;
import android.util.Log;

import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.rxjava3.PagingRx;

import com.example.day_after_day.logic.model.ApiResponse;
import com.example.day_after_day.logic.model.Discover;
import com.example.day_after_day.logic.model.Music;
import com.example.day_after_day.logic.model.MusicResponse;
import com.example.day_after_day.logic.network.api.ApiService;
import com.example.day_after_day.ui.UI_Data.CommendPagingSource;
import com.example.day_after_day.ui.UI_Data.DiscoverPagingSource;

import io.reactivex.rxjava3.core.Flowable;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Repository {
    private ApiService apiService;
    public Repository(){
        apiService = RetrofitClient.getApiService(RetrofitClient.BASE_URL);
      //  apiService_music = RetrofitClient.getApiService_music();
    }
    public void  getMusicdata(final Musiccallback callback){
        apiService = RetrofitClient.getApiService(RetrofitClient.MUSIC_URL);
        Call<MusicResponse> call = apiService.getMusic(ApiService.Constants.MUSIC_URL);
        call.enqueue(new Callback<MusicResponse>() {
            @Override
            public void onResponse(Call<MusicResponse> call, Response<MusicResponse> response) {
                if(response.isSuccessful()&&response.body()!=null){
                    callback.onvidoLoaded(response.body());
                    Log.d("Main3","返回数据了music");
                }else{
                    callback.onError("Failed to video");
                }
            }

            @Override
            public void onFailure(Call<MusicResponse> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

     public interface Musiccallback{
        void onvidoLoaded(MusicResponse response);
        void onError(String message);
     }
     //主页推荐
    public Flowable<PagingData<ApiResponse.ItemList>> getHomePageRecommendPagingData() {
        return PagingRx.getFlowable(
                new Pager<>(
                        new PagingConfig(50),
                        () -> new CommendPagingSource(apiService)
                )
        );
    }
    //主页发现
    public Flowable<PagingData<Discover.Item>>  getHomePageDiscoverPagingData(){
        return PagingRx.getFlowable(
                new Pager<>(
                        new PagingConfig(50),
                        ()->new DiscoverPagingSource(apiService)
                )
        );
    }
}
