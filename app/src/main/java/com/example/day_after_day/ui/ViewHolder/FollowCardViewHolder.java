package com.example.day_after_day.ui.ViewHolder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.day_after_day.R;

public class FollowCardViewHolder extends RecyclerView.ViewHolder {
        public final ImageView ivVideo;
        public final ImageView ivAvatar;
        public final TextView tvVideoDuration;
        public final TextView tvDescription;
        public final TextView tvTitle;
        public final ImageView ivShare;
        public final TextView tvLabel;
        public final ImageView ivChoiceness;

        public FollowCardViewHolder(View view) {
            super(view);
            ivVideo = view.findViewById(R.id.ivVideo);
            ivAvatar = view.findViewById(R.id.ivAvatar);
            tvVideoDuration = view.findViewById(R.id.tvVideoDuration);
            tvDescription = view.findViewById(R.id.tvDescription);
            tvTitle = view.findViewById(R.id.tvTitle);
            ivShare = view.findViewById(R.id.ivShare);
            tvLabel = view.findViewById(R.id.tvLabel);
            ivChoiceness = view.findViewById(R.id.ivChoiceness);
        }
    }
