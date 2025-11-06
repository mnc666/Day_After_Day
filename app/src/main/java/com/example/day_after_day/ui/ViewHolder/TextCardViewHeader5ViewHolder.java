package com.example.day_after_day.ui.ViewHolder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.day_after_day.R;

public   class TextCardViewHeader5ViewHolder extends RecyclerView.ViewHolder {
        public final TextView tvTitle5;
        public final TextView tvFollow;
        public final ImageView ivInto5;

        public TextCardViewHeader5ViewHolder(View view) {
            super(view);
            tvTitle5 = view.findViewById(R.id.tvTitle5);
            tvFollow = view.findViewById(R.id.tvFollow);
            ivInto5 = view.findViewById(R.id.ivInto5);
        }
    }
