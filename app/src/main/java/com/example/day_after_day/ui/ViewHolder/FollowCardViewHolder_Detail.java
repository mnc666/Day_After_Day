package com.example.day_after_day.ui.ViewHolder;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.day_after_day.R;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;

import de.hdodenhof.circleimageview.CircleImageView;

public class FollowCardViewHolder_Detail extends RecyclerView.ViewHolder {
        public GSYVideoPlayer videoPlayer;
        public ViewPager2 viewPagerPhotos;
        public ImageView ivPullDown;
        public TextView tvPhotoCount;
        public ImageView ivAvatar;
        public CircleImageView ivAvatarStar;
        public TextView tvNickName;
        public TextView tvPrivateLetter;
        public TextView tvFollow;
        public TextView tvDescription;
        public TextView tvTagName;
        public ImageView ivCollectionCount;
        public TextView tvCollectionCount;
        public ImageView ivReply;
        public TextView tvReplyCount;
        public ImageView ivFavorites;
        public TextView tvFavorites;
        public ImageView ivShare;
        public FrameLayout flHeader;
        public LinearLayout llUgcInfo;

        public FollowCardViewHolder_Detail(View view) {
            super(view);
            videoPlayer = view.findViewById(R.id.videoPlayer);
            viewPagerPhotos = view.findViewById(R.id.viewPagerPhotos);
            ivPullDown = view.findViewById(R.id.ivPullDown);
            tvPhotoCount = view.findViewById(R.id.tvPhotoCount);
            ivAvatar = view.findViewById(R.id.ivAvatar);
            ivAvatarStar = view.findViewById(R.id.ivAvatarStar);
            tvNickName = view.findViewById(R.id.tvNickName);
            tvPrivateLetter = view.findViewById(R.id.tvPrivateLetter);
            tvFollow = view.findViewById(R.id.tvFollow);
            tvDescription = view.findViewById(R.id.tvDescription);
            tvTagName = view.findViewById(R.id.tvTagName);
            ivCollectionCount = view.findViewById(R.id.ivCollectionCount);
            tvCollectionCount = view.findViewById(R.id.tvCollectionCount);
            ivReply = view.findViewById(R.id.ivReply);
            tvReplyCount = view.findViewById(R.id.tvReplyCount);
            ivFavorites = view.findViewById(R.id.ivFavorites);
            tvFavorites = view.findViewById(R.id.tvFavorites);
            ivShare = view.findViewById(R.id.ivShare);
            flHeader = view.findViewById(R.id.flHeader);
            llUgcInfo = view.findViewById(R.id.llUgcInfo);
        }
    }
