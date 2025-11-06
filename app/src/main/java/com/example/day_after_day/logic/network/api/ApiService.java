package com.example.day_after_day.logic.network.api;

import com.example.day_after_day.logic.model.ApiResponse;
import com.example.day_after_day.logic.model.Discover;
import com.example.day_after_day.logic.model.Music;
import com.example.day_after_day.logic.model.MusicResponse;
import com.example.day_after_day.logic.network.RetrofitClient;

import io.reactivex.rxjava3.core.Single;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Url;

public interface ApiService {

     //主页推荐页面
    @GET
    Single<ApiResponse> getHomePageRecommend(@Url String url);
    //主页发现页面
    @GET
    Single<Discover> getHomePageDiscover(@Url String url);
    //音乐搜索
    @GET
    Call<MusicResponse> getMusic(@Url String url);
    //音乐详细
    @GET
    Call<Music> getMusicContent(@Url String url);


    class Constants{
        public static final String HOMEPAGE_RECOMMEND_URL = RetrofitClient.BASE_URL +"api/v5/index/tab/allRec";

        public static final String HOMEPAGE_DISCOVER_URL = RetrofitClient.BASE_URL+"api/v7/community/tab/rec";

        public static  String MUSIC_URL = RetrofitClient.MUSIC_URL+"?gm=离开你的依赖&num&type=json";

        public static  String MUSIC_URLCONTENT = RetrofitClient.MUSIC_URL+"?gm=离开你的依赖&n=1&type=json";

    }
}
