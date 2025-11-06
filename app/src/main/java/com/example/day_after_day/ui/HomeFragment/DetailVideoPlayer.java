package com.example.day_after_day.ui.HomeFragment;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;

import com.example.day_after_day.R;
import com.example.day_after_day.util.ImagDo;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;

/**
 * UGC详情页面视频播放器
 * 自定义GSYVideoPlayer，用于控制视频播放UI的显示逻辑
 */
public class DetailVideoPlayer extends StandardGSYVideoPlayer {
    /**
     * 是否第一次加载视频
     * 用于隐藏进度条、播放按钮等UI
     * 播放完成后，重新加载视频，会重置为true
     */
    private boolean initFirstLoad = true;

    public DetailVideoPlayer(Context context, Boolean fullFlag) {
        super(context, fullFlag);
    }

    public DetailVideoPlayer(Context context) {
        super(context);
    }

    public DetailVideoPlayer(Context context, AttributeSet attrs) {
        super(context, attrs);
    }
    /**
     * 获取布局资源ID
     * @return 自定义布局的资源ID
     */
    @Override
    public int getLayoutId(){
        return R.layout.layout_detail_video;
    }
    //更新播放/暂停按钮的图标
    //根据视频播放状态动态切换图标
    @Override
    public void updateStartImage(){
        if(mStartButton instanceof ImageView){
            ImageView imageView = (ImageView) mStartButton;

            if(mCurrentState == GSYVideoView.CURRENT_STATE_PLAYING){
                // 播放中显示暂停图标
                imageView.setImageResource(R.drawable.ic_pause);
            } else if(mCurrentState == GSYVideoView.CURRENT_STATE_ERROR){
                // 错误状态显示播放图标
                imageView.setImageResource(R.drawable.ic_play);
            } else if(mCurrentState == GSYVideoView.CURRENT_STATE_AUTO_COMPLETE){
                // 播放完成显示刷新图标
                imageView.setImageResource(R.drawable.ic_research);
            }else {
                // 其他状态显示播放图标
                imageView.setImageResource(R.drawable.ic_play);
            }
    }else {
            super.updateStartImage();
        }
}
    /**
     * 切换到正常状态UI
     * 视频初始化完成，但未开始播放的状态
     */
    @Override
    public void changeUiToNormal() {
        super.changeUiToNormal();
        // 重置首次加载标志
        initFirstLoad = true;
    }
    //切换到准备中状态UI,视频正在准备播放的状态
    @Override
    public void  changeUiToPreparingShow(){
        super.changeUiToPreparingShow();
        //隐藏进度条
        mBottomContainer.setVisibility(GONE);
    }
    /**
     * 切换到播放中状态UI
     * 视频正在播放的状态
     */
    @Override
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        // 如果是第一次加载，隐藏底部控制栏
        if (initFirstLoad) {
            mBottomContainer.setVisibility(GONE);
        }
        initFirstLoad = false;
    }

    /**
     * 切换到缓冲中状态UI
     * 视频播放过程中缓冲的状态
     */
    @Override
    public void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
        if (initFirstLoad) {
            // 第一次加载时隐藏播放按钮
            mStartButton.setVisibility(GONE);
            initFirstLoad = false;
        } else {
            // 非第一次加载时显示播放按钮
            mStartButton.setVisibility(VISIBLE);
        }
    }

    /**
     * 切换到暂停状态UI
     * 视频暂停播放的状态
     */
    @Override
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();
        // 保持父类实现，可在此添加自定义暂停UI逻辑
    }

    /**
     * 切换到播放完成状态UI
     * 视频播放结束的状态
     */
    @Override
    public void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
        // 隐藏底部控制栏
        mBottomContainer.setVisibility(GONE);
    }

    /**
     * 切换到错误状态UI
     * 视频播放出错的狀態
     */
    @Override
    public void changeUiToError() {
        super.changeUiToError();
        // 保持父类实现，可在此添加自定义错误UI逻辑
    }

    /**
     * 获取底部控制栏容器
     * @return 底部控制栏View
     */
    public Object getBottomContainer() {
        return mBottomContainer;
    }
}
