package com.example.day_after_day.ui.ViewModel;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.day_after_day.logic.network.Repository;
import com.example.day_after_day.logic.network.api.ApiService;
import com.google.android.exoplayer2.C;

public class CommendViewModelFactory implements ViewModelProvider.Factory {
    private final Repository repository;
    public CommendViewModelFactory(Repository repository){
        this.repository = repository;
    }
    @NonNull
    @Override
    public <T extends ViewModel> T create (@NonNull Class<T> modelclass){
        if(modelclass.isAssignableFrom(Commendviewmodel.class)){
            return (T) new Commendviewmodel(repository);
        }else {
            throw new IllegalArgumentException("Unknow viewmodel class");
        }
    }
}
