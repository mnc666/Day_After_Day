package com.example.day_after_day.ui.ViewHolder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.day_after_day.R;

import de.hdodenhof.circleimageview.CircleImageView;

public class FollowCardViewHolder_dis  extends RecyclerView.ViewHolder {
        public ImageView ivBgPicture;
        public TextView tvChoiceness;
        public ImageView ivLayers;
        public ImageView ivPlay;
        public TextView tvDescription;
        public ImageView ivAvatar;
        public CircleImageView ivRoundAvatar;
        public TextView tvNickName;
        public TextView tvCollectionCount;

        public FollowCardViewHolder_dis(View view) {
            super(view);
            ivBgPicture = view.findViewById(R.id.ivBgPicture);
            tvChoiceness = view.findViewById(R.id.tvChoiceness);
            ivLayers = view.findViewById(R.id.ivLayers);
            ivPlay = view.findViewById(R.id.ivPlay);
            tvDescription = view.findViewById(R.id.tvDescription);
            ivAvatar = view.findViewById(R.id.ivAvatar);
            ivRoundAvatar = view.findViewById(R.id.ivRoundAvatar);
            tvNickName = view.findViewById(R.id.tvNickName);
            tvCollectionCount = view.findViewById(R.id.tvCollectionCount);
        }
}
