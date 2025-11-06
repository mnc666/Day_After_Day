package com.example.day_after_day.ui.Adapter;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.day_after_day.MyApplication;
import com.github.chrisbanes.photoview.PhotoView;
import com.example.day_after_day.R;
import com.example.day_after_day.logic.model.Discover;
import com.example.day_after_day.ui.HomeFragment.DetailActivity;
import com.example.day_after_day.ui.ViewHolder.FollowCardViewHolder_Detail;
import com.example.day_after_day.ui.ViewHolder.RecyclerViewHelp;
import com.example.day_after_day.util.ImagDo;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

import java.util.List;

public class DetailAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private DetailActivity activity;
    private List<Discover.Item> dataList;
    // 视图类型常量
    private static final String TAG = "UgcDetailAdapter";
    private static final String PGC_USER_TYPE = "PGC";
    private static final String NORMAL_USER_TYPE = "NORMAL";
    public DetailAdapter(DetailActivity activity, List<Discover.Item> dataList) {
        this.activity = activity;
        this.dataList = dataList;
    }
    @Override
    public int getItemViewType(int position) {
        if (dataList == null || position >= dataList.size()) {
            return -1;
        }

        Discover.Item item = dataList.get(position);
        if (item.getType().equals("communityColumnsCard")) {
            if (item.getData().getDataType().equals("FollowCard")) {
                return 5;
            }
        }
        return -1;
    }


    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return   RecyclerViewHelp.getViewHolder(parent,viewType);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {

        if(holder instanceof FollowCardViewHolder_Detail){
            Log.d("Main3","数据来了，继续");
            bindFollowCardViewHolder((FollowCardViewHolder_Detail) holder,position);
        }else{
            holder.itemView.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return dataList!=null?dataList.size():0;
    }
    /**
     * 绑定FollowCard类型视图的数据
     */
    private void bindFollowCardViewHolder(FollowCardViewHolder_Detail holder, int position) {
        Discover.Item item = dataList.get(position);

        // 初始化视图状态
        holder.videoPlayer.setVisibility(View.GONE);
        holder.viewPagerPhotos.setVisibility(View.GONE);
        holder.flHeader.setVisibility(View.VISIBLE);
        holder.llUgcInfo.setVisibility(View.VISIBLE);

        // 设置顶部下拉关闭按钮
        holder.ivPullDown.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.finish();
            }
        });

        // 设置用户信息
        ImagDo.load(holder.ivAvatar,item.getData().getContent().getData().getOwner().getAvatar(),4f);
        holder.ivAvatarStar.setVisibility(item.getData().getContent().getData().getOwner().getExpert() ? View.VISIBLE : View.GONE);
        holder.tvNickName.setText(item.getData().getContent().getData().getOwner().getNickname());

        // 设置描述信息
        String description = item.getData().getContent().getData().getDescription();
        holder.tvDescription.setText(description);
        holder.tvDescription.setVisibility(description.isEmpty() ? View.GONE : View.VISIBLE);
/*
        // 设置标签信息
        List<Discover.ItemData.Content.Data.Tag> tags = item.getData().getContent().getData().getTags().content.data.tags;
        if (tags != null && !tags.isEmpty()) {
            holder.tvTagName.setText(tags.get(0).name);
            holder.tvTagName.setVisibility(View.VISIBLE);
        } else {
            holder.tvTagName.setVisibility(View.GONE);
        }
*/
        // 设置互动数据
        holder.tvCollectionCount.setText(String.valueOf(item.getData().getContent().getData().getConsumption().getCollectionCount()));
        holder.tvReplyCount.setText(String.valueOf(item.getData().getContent().getData().getConsumption().getReplyCount()));

        // 设置点击监听器
        setClickListeners(holder, item);

        // 根据内容类型设置不同的展示方式
        String contentType = item.getData().getContent().getType();
        if ("video".equals(contentType)) {
            setupVideoContent(holder, item, position);
        } else if ("ugcPicture".equals(contentType)) {
            setupPhotoContent(holder, item);
        }
    }
    /**
     * 设置视频内容
     */
    private void setupVideoContent(FollowCardViewHolder_Detail holder, Discover.Item item, int position) {
        holder.videoPlayer.setVisibility(View.VISIBLE);

        GSYVideoPlayer videoPlayer = holder.videoPlayer;
        // 设置视频封面
        ImageView cover = new ImageView(activity);
        cover.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ImagDo.load(cover,item.getData().getContent().getData().getCover().getDetail(),4f);

        // 移除可能存在的父视图
        if (cover.getParent() != null) {
            ((ViewGroup) cover.getParent()).removeView(cover);
        }

        // 配置视频播放器
        videoPlayer.setThumbImageView(cover);
        videoPlayer.setThumbPlay(true);
        videoPlayer.setIsTouchWiget(false);
        videoPlayer.setLooping(true);
        videoPlayer.setPlayTag(TAG);
        videoPlayer.setPlayPosition(position);


        // 设置视频源
        videoPlayer.setUp(item.getData().getContent().getData().getPlayUrl(), false, null);
    }

    /**
     * 设置图片内容
     */
    private void setupPhotoContent(FollowCardViewHolder_Detail holder, Discover.Item item) {
        holder.viewPagerPhotos.setVisibility(View.VISIBLE);

        List<String> urls = item.getData().getContent().getData().getUrls();
        if (urls != null && !urls.isEmpty()) {
            holder.viewPagerPhotos.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);
            holder.viewPagerPhotos.setOffscreenPageLimit(1);
            holder.viewPagerPhotos.setAdapter(new PhotosAdapter(urls, holder));

            // 设置图片数量显示
            if (urls.size() > 1) {
                holder.tvPhotoCount.setVisibility(View.VISIBLE);
                String countText = String.format(MyApplication.getContext().getResources().getString(R.string.photo_count), 1, urls.size());
                holder.tvPhotoCount.setText(countText);
            } else {
                holder.tvPhotoCount.setVisibility(View.GONE);
            }

            // 设置页面切换监听
            holder.viewPagerPhotos.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
                @Override
                public void onPageSelected(int position) {
                    super.onPageSelected(position);
                    String countText = String.format(MyApplication.getContext().getResources().getString(R.string.photo_count), position + 1, urls.size());
                    holder.tvPhotoCount.setText(countText);
                }
            });
        }
    }

    /**
     * 设置各种按钮的点击监听
     */
    private void setClickListeners(FollowCardViewHolder_Detail holder, Discover.Item item) {
        View.OnClickListener clickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int id = v.getId();
                if (id == R.id.tvPrivateLetter || id == R.id.tvFollow ||
                        id == R.id.ivCollectionCount || id == R.id.tvCollectionCount ||
                        id == R.id.ivFavorites || id == R.id.tvFavorites) {
                    Toast.makeText(activity,"暂不支持功能", Toast.LENGTH_SHORT).show();
                } else if (id == R.id.ivShare) {
                    // 显示分享对话框
                    showShareDialog(activity, getShareContent(item));
                } else if (id == R.id.ivReply || id == R.id.tvReplyCount) {
                    // 暂不支持功能提示
                    Toast.makeText(activity,"暂不支持功能", Toast.LENGTH_SHORT).show();
                }
            }
        };

        holder.tvPrivateLetter.setOnClickListener(clickListener);
        holder.tvFollow.setOnClickListener(clickListener);
        holder.ivCollectionCount.setOnClickListener(clickListener);
        holder.tvCollectionCount.setOnClickListener(clickListener);
        holder.ivReply.setOnClickListener(clickListener);
        holder.tvReplyCount.setOnClickListener(clickListener);
        holder.ivFavorites.setOnClickListener(clickListener);
        holder.tvFavorites.setOnClickListener(clickListener);
        holder.ivShare.setOnClickListener(clickListener);
    }

    /**
     * 获取分享内容
     */
    private String getShareContent(Discover.Item item) {
        String linkUrl = "https://www.eyepetizer.net/detail.html?vid=" + item.getData().getContent().getData().getid() +
                "&utm_campaign=routine&utm_medium=share&utm_source=others&uid=0&resourceType=" + item.getData().getContent().getData().getResourceType();
        return item.getData().getContent().getData().getOwner().getNickname() + " 在" +"Day_After_Day"+ "发表了作品：\n「" +
                item.getData().getContent().getData().getDescription()+ "」\n" + linkUrl;
    }

    /**
     * 显示分享对话框
     */
    private void showShareDialog(DetailActivity activity, String shareContent) {
        // 实现分享对话框逻辑
        // 这里需要根据具体实现来完善
    }
    /**
     * 图片适配器
     */
    public static class PhotosAdapter extends RecyclerView.Adapter<PhotosAdapter.ViewHolder> {
        private List<String> dataList;
        private FollowCardViewHolder_Detail ugcHolder;

        public PhotosAdapter(List<String> dataList, FollowCardViewHolder_Detail ugcHolder) {
            this.dataList = dataList;
            this.ugcHolder = ugcHolder;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            PhotoView photoView = new PhotoView(parent.getContext());
            photoView.setLayoutParams(new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
            ));
            return new ViewHolder(photoView);
        }

        @Override
        public int getItemCount() {
            return dataList != null ? dataList.size() : 0;
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            ImagDo.load(holder.photoView,dataList.get(position) ,4f);
            holder.photoView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                   // ugcHolder.switchHeaderAndUgcInfoVisibility();
                }
            });
        }

        /**
         * 图片视图持有者
         */
        public static class ViewHolder extends RecyclerView.ViewHolder {
            public PhotoView photoView;

            public ViewHolder(PhotoView photoView) {
                super(photoView);
                this.photoView = photoView;
            }
        }
    }
}
