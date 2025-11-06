package com.example.day_after_day.ui.ViewModel;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.day_after_day.logic.network.Repository;

public class DiscoverViewModelFactory implements ViewModelProvider.Factory {
    private final Repository repository;
    public DiscoverViewModelFactory(Repository repository){
        this.repository = repository;
    }
    @NonNull
    @Override
    public  <T extends ViewModel> T create (@NonNull Class<T> modelclass){
        if(modelclass.isAssignableFrom(Discoverviewmodel.class)){
            return (T) new Discoverviewmodel(repository);
        }else{
            throw new IllegalArgumentException("Unkow viewmodel class");
        }
    }
}
