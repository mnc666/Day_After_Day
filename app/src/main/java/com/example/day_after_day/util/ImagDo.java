package com.example.day_after_day.util;

import android.content.res.Resources;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

// ImageLoader.java - 图片加载工具类
public class ImagDo {
        public static void load(ImageView imageView, String url, float radius) {
            Glide.with(imageView.getContext())
                    .load(url)
                    .into(imageView);
        }

        public static int dp2px(float dp) {
            return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
        }

}
