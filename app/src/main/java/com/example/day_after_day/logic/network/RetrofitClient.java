package com.example.day_after_day.logic.network;

import com.example.day_after_day.logic.network.api.ApiService;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    public static final String BASE_URL = "http://baobab.kaiyanapp.com/";
    public static  final String MUSIC_URL = "https://api.icofun.cn/api/migu.php";
    private static Retrofit retrofit = null;


    public static Retrofit getClient(String url) {
        if (retrofit == null) {
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .addInterceptor(new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
                    .build();

            retrofit = new Retrofit.Builder()
                    .baseUrl(url)
                    .client(okHttpClient)
                    .addConverterFactory(GsonConverterFactory.create())
                    .addCallAdapterFactory(RxJava3CallAdapterFactory.create())//使用Rxjava分页
                    .build();
        }
        return retrofit;
    }


    public static ApiService getApiService(String url) {
        return getClient(url).create(ApiService.class);
    }


}
