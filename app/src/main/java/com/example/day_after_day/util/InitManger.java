package com.example.day_after_day.util;

import android.content.Context;
import android.content.SharedPreferences;

//初始化管理
public class InitManger {
    //SharedPreferences文件名
    private static final String NAME_file = "app_int";
    //存储初始化状态键名
    private static  final  String KEY ="init_do";

    private SharedPreferences sharedPreferences;
    public InitManger(Context context){
        //获取sharedPreference的实例
        sharedPreferences = context.getSharedPreferences(NAME_file,Context.MODE_PRIVATE);
    }
    //检查是否需要执行初始化操作
    public boolean needInit(){
        //从SharedPreferences读取初始化状态，默认值为flase
        return  !sharedPreferences.getBoolean(KEY,false);
    }
    //标记初始化完成
    public void setInitDone(){
        sharedPreferences.edit().putBoolean(KEY,true).apply();
    }
}
