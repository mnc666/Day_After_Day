package com.example.day_after_day.ui.ViewHolder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.day_after_day.R;

public class VideoSmallCardViewHolder extends RecyclerView.ViewHolder {
        public final ImageView ivPicture;
        public final TextView tvVideoDuration;
        public final TextView tvTitle;
        public final TextView tvDescription;
        public final ImageView ivShare;

        public VideoSmallCardViewHolder(View view) {
            super(view);
            ivPicture = view.findViewById(R.id.ivPicture);
            tvVideoDuration = view.findViewById(R.id.tvVideoDuration);
            tvTitle = view.findViewById(R.id.tvTitle);
            tvDescription = view.findViewById(R.id.tvDescription);
            ivShare = view.findViewById(R.id.ivShare);
        }
    }
