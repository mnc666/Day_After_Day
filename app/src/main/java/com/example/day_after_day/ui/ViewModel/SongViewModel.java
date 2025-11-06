package com.example.day_after_day.ui.ViewModel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.day_after_day.logic.dao.Song;
import com.example.day_after_day.ui.Music.Fragmenttwo;

public class SongViewModel extends ViewModel {
         private MutableLiveData<Song> songviewmodel = new MutableLiveData<>();
         private  Fragmenttwo fragmenttwo;

         public void setViewModel(Song song){
             songviewmodel.postValue(song);
             //fragmenttwo.setData(song);
             Log.d("Main3","数据来了songviewmodel"+song.name);
         }
         public LiveData<Song> get(){return songviewmodel;}
}
