package com.example.day_after_day.ui.ViewModel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.day_after_day.logic.model.Music;
import com.example.day_after_day.logic.model.MusicResponse;
import com.example.day_after_day.logic.network.Repository;

public class Music_Model extends ViewModel {
    private MutableLiveData<MusicResponse> music = new MutableLiveData<>();
    private MutableLiveData<Boolean> isLoading = new MutableLiveData<>();
    private MutableLiveData<String> erro = new MutableLiveData<>();
    private Repository repository;
    public Music_Model(){
        repository = new Repository();
    }
    public void loadMusic(){
        isLoading.setValue(true);
        repository.getMusicdata(new Repository.Musiccallback(){
            @Override
            public void onvidoLoaded(MusicResponse response) {
                Log.d("Main3","来了"+response.getData().get(0).getTitle());
                isLoading.postValue(false);
                music.postValue(response);
            }

            @Override
            public void onError(String message) {
                isLoading.postValue(false);
                erro.postValue(message);
            }
        });
    }
    public LiveData<MusicResponse> getmusic(){
        return music;
    }
    public LiveData<Boolean> getisLoading(){
        return isLoading;
    }
    public LiveData<String> geterro(){
        return erro;
    }
}
