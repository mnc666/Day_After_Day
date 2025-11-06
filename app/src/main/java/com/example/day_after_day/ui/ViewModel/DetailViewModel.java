package com.example.day_after_day.ui.ViewModel;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModel;

import com.example.day_after_day.logic.model.Discover;

import java.util.ArrayList;
import java.util.List;

public class DetailViewModel extends ViewModel {
    public List<Discover.Item> dataList;
    public int itemPosition =-1;

    public List<Discover.Item> getDataList(){return dataList;}
    public void setDataList(List<Discover.Item> list){this.dataList = list;}
    public void  setItemPosition(int itemPosition){this.itemPosition =itemPosition;}
    public int getItemPosition(){return itemPosition;}
}
