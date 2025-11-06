package com.example.day_after_day.ui.HomeFragment;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.day_after_day.R;
import com.example.day_after_day.logic.model.P_VideoData;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.shuyu.gsyvideoplayer.GSYBaseActivityDetail;
import com.shuyu.gsyvideoplayer.builder.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;

public class VideoDetailActivity extends GSYBaseActivityDetail<StandardGSYVideoPlayer> {
    private P_VideoData pVideoData;
    private SimpleExoPlayer player;
    private static final String TAG = "videodata";

    private StandardGSYVideoPlayer detailplayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_video_detail);
        /*
        videoData = (ApiResponse.VideoData) getIntent().getParcelableExtra("video_data");
        if (videoData == null) {
            finish();
            return;
        }
*/
        pVideoData = getIntent().getParcelableExtra(TAG);

        initViews();
        initVideoBuilderMode();
        //允许window的内容可以上移到刘海屏状态栏
        if(getWindow()!=null&& Build.VERSION.SDK_INT>=Build.VERSION_CODES.P){
            WindowManager.LayoutParams ip = getWindow().getAttributes();
            ip.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            getWindow().setAttributes(ip);
        }
    }

    public static void start(Context context, P_VideoData pVideoData){
        Intent intent = new Intent(context, VideoDetailActivity.class);
        intent.putExtra(TAG,pVideoData);
        context.startActivity(intent);
    }

    private void initViews() {
        detailplayer = (StandardGSYVideoPlayer) findViewById(R.id.detail_player);
        TextView tvTitle = findViewById(R.id.tv_titlev);
        TextView tvDescription = findViewById(R.id.tv_descriptionv);
        TextView tvAuthor = findViewById(R.id.tv_authorv);
        ImageView ivAuthor = findViewById(R.id.iv_authorv);
         //添加tiltle;
        detailplayer.getTitleTextView().setVisibility(View.GONE);
        detailplayer.getBackButton().setVisibility(View.GONE);
        tvTitle.setText(pVideoData.getTitle());
        tvDescription.setText(pVideoData.getDescription());
        tvAuthor.setText(pVideoData.getAuthorname());

        Glide.with(this)
               .load(pVideoData.getAuthorIcon())
                .circleCrop()
                .into(ivAuthor);
   }



    @Override
    protected void onDestroy() {
        super.onDestroy();
        releasePlayer();
    }

    @Override
    public StandardGSYVideoPlayer getGSYVideoPlayer() {
        return detailplayer;
    }

    @Override
    public GSYVideoOptionBuilder getGSYVideoOptionBuilder() {
        ImageView imageView = new ImageView(this);
        loadCover(imageView, pVideoData.getAuthorIcon());
        return new GSYVideoOptionBuilder()
                .setThumbImageView(imageView)          // 设置视频缩略图显示的ImageView控件
                .setUrl(pVideoData.getPlayUrl())
                .setVideoTitle("视频")                         // 设置视频标题显示内容
                .setIsTouchWiget(true)                        // 是否开启触摸控件（true=开启，允许手势操作）
                .setRotateViewAuto(true)// 是否自动旋转（false=不自动旋转，手动控制）
                .setAutoFullWithSize(true)
                .setLockLand(false)                            // 是否锁定横屏（false=不锁定，可以横竖屏切换）
                .setShowFullAnimation(false)  //打开动画
                .setNeedLockFull(true)                     // 是否需要锁定全屏（true=全屏时显示锁屏按钮）
                .setSeekRatio(1);                          // 设置进度条触摸的敏感度（1=正常敏感度，值越大拖动越灵敏）
    }

    @Override
    public void clickForFullScreen() {

    }
    //是否允许旋转横屏
    @Override
    public boolean getDetailOrientationRotateAuto() {
        return true;
    }
    private void loadCover(ImageView view,String url){
         // 设置图片的缩放类型为居中裁剪（保持宽高比，填满ImageView）
        view.setScaleType(ImageView.ScaleType.CENTER_CROP);
          // 设置默认的占位图片，在加载完成前显示
        view.setImageResource(R.drawable.execisetb);
        Glide.with(this.getApplicationContext())
                .setDefaultRequestOptions(
                         // 创建新的请求配置选项
                        new RequestOptions()
                                   // 对于视频文件：设置提取第3000000微秒（3秒）的帧作为封面
                                .frame(3000000)
                                 // 设置图片裁剪方式为居中裁剪
                                .centerCrop()
                                  // 设置加载失败时显示的图片
                                .error(R.drawable.usertb)
                                    // 设置加载过程中显示的占位图片
                                .placeholder(R.drawable.hometb)
                ).load(url).into(view);    // 加载指定URL的图片（可能是网络图片或本地文件）
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (player != null) {
            player.setPlayWhenReady(false);
        }
    }

    private void releasePlayer() {
        if (player != null) {
            player.release();
            player = null;
        }
    }
}