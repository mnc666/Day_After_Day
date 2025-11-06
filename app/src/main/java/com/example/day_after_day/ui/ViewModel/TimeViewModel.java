package com.example.day_after_day.ui.ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class TimeViewModel extends ViewModel {
    private MutableLiveData<Integer> time = new MutableLiveData<>(0);
    private MutableLiveData<Float> progress = new MutableLiveData<>(0.0f);
    //记录离开的界面子项
    private int item =0;
    private MutableLiveData<Integer> drawcurrent = new MutableLiveData<>(0);
    private MutableLiveData<Boolean> drawok = new MutableLiveData<>(false);
    private MutableLiveData<Float> total = new MutableLiveData<>(0f);

    public LiveData<Integer> getDrawcurrent() {
        return drawcurrent;
    }

    public void setDrawcurrent(int drawcurrent) {
        this.drawcurrent.setValue(drawcurrent);
    }
    public LiveData<Float> getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total.setValue(total);
    }
    public LiveData<Boolean> getDrawok() {
        return drawok;
    }

    public void setDrawok(boolean drawok) {
        this.drawok.setValue(drawok);
    }

    public void setTime(int time) {
        this.time.setValue(time);
    }
    public void setItem(int item){
        this.item =item;
    }
    public int getItem(){return item;}
    public LiveData<Integer> getTime() {
        return time;
    }


    public LiveData<Float> getProgress() {
        return progress;
    }

    public void setProgress(Float progress) {
        this.progress.setValue(progress);
    }
}
