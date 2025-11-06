package com.example.day_after_day.ui.HomeFragment;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.example.day_after_day.R;
import com.example.day_after_day.databinding.ActivityDetailBinding;
import com.example.day_after_day.logic.model.Discover;
import com.example.day_after_day.ui.Adapter.DetailAdapter;
import com.example.day_after_day.ui.ViewModel.DetailViewModel;
import com.example.day_after_day.util.IntentDataHolderUtil;
import com.shuyu.gsyvideoplayer.GSYVideoADManager;

import java.util.List;

public class DetailActivity extends AppCompatActivity {

    private ActivityDetailBinding binding;
    private DetailViewModel viewModel;
    //viewPager页面回调
    private ViewPager2.OnPageChangeCallback onPageChangeCallback =null;
    private  DetailAdapter adapter;
    // Intent参数键值
    public static final String TAG = "UgcDetailActivity";
    public static final String EXTRA_RECOMMEND_ITEM_LIST_JSON = "recommend_item_list";
    public static final String EXTRA_RECOMMEND_ITEM_JSON = "recommend_item";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }
    @Override
    public void setContentView(View view){
        //检查参数有效性，只有参数有效才能设置contentView
        if(checkArguments()){
            super.setContentView(view);
            viewModel = new ViewModelProvider(this).get(DetailViewModel.class);
            setupViews();
           // setStatusBarBackground(R.color.black);
        }
    }
    /**
     * 检查Intent参数是否有效
     * @return true-参数有效，false-参数无效
     */
    private boolean checkArguments() {
        List<Discover.Item> dataList = IntentDataHolderUtil.getInstance().getData(EXTRA_RECOMMEND_ITEM_LIST_JSON);
        Discover.Item currentItem = IntentDataHolderUtil.getInstance().getData(EXTRA_RECOMMEND_ITEM_JSON);

        if (dataList == null || dataList.isEmpty() || currentItem == null) {
            finish();
            return false;
        }
        return true;
    }

    @Override
    public void onPause(){
        super.onPause();
        GSYVideoADManager.onPause();
    }
    @Override
    public void onResume(){
        super.onResume();
        GSYVideoADManager.onResume();
    }
    @Override
    protected void onDestroy(){
        super.onDestroy();
        //释放所有视频资源
        GSYVideoADManager.releaseAllVideos();
        //注销Viewpage页面回调
        if(onPageChangeCallback!=null){
            binding.viewPager.unregisterOnPageChangeCallback(onPageChangeCallback);
            onPageChangeCallback = null;
        }
        binding =null;
    }

    protected void setupViews() {
        // 如果ViewModel中没有数据，从Intent中获取
        if (viewModel.getDataList() == null) {
            viewModel.setItemPosition(getCurrentItemPosition());
            List<Discover.Item> dataList = IntentDataHolderUtil.getInstance().getData(EXTRA_RECOMMEND_ITEM_LIST_JSON);
            viewModel.setDataList(dataList);
        }

        // 数据为空时提示错误并关闭页面
        if (viewModel.getDataList() == null) {
            finish();
        } else {
            // 初始化适配器并设置ViewPager
            adapter = new DetailAdapter(this, viewModel.getDataList());
            binding.viewPager.setAdapter(adapter);// 将适配器设置给ViewPager2，用于提供页面内容
            binding.viewPager.setOrientation(ViewPager2.ORIENTATION_VERTICAL);// 设置ViewPager2的滑动方向为垂直方向（实现上下滑动效果）
            binding.viewPager.setOffscreenPageLimit(1);// 设置预加载页面数量为1，即当前页面的前后各缓存一个页面，平衡内存和流畅度
            binding.viewPager.setCurrentItem(viewModel.getItemPosition(), false);// 设置ViewPager2的当前显示项，使用ViewModel中保存的位置，false表示不启用滚动动画
        }
    }
    /**
     * 获取当前Item在列表中的位置
     * @return 当前Item的位置索引
     */
    private int getCurrentItemPosition() {
        List<Discover.Item> list = IntentDataHolderUtil.getInstance().getData(EXTRA_RECOMMEND_ITEM_LIST_JSON);
        Discover.Item currentItem = IntentDataHolderUtil.getInstance().getData(EXTRA_RECOMMEND_ITEM_JSON);

        if (list != null && currentItem != null) {
            for (int i = 0; i < list.size(); i++) {
                if (currentItem.equals(list.get(i))) {
                    viewModel.setItemPosition(i);
                    break;
                }
            }
        }
        return viewModel.getItemPosition();
    }
    /**
     * 启动UgcDetailActivity的静态方法
     * @param context 上下文
     * @param dataList 数据列表
     * @param currentItem 当前显示的项目
     */
    public static void start(Activity context, List<Discover.Item> dataList, Discover.Item currentItem) {
        // 将数据存入IntentDataHolderUtil
        IntentDataHolderUtil.getInstance().setData(EXTRA_RECOMMEND_ITEM_LIST_JSON, dataList);
        IntentDataHolderUtil.getInstance().setData(EXTRA_RECOMMEND_ITEM_JSON, currentItem);

        Intent starter = new Intent(context, DetailActivity.class);
        context.startActivity(starter);
    }
}