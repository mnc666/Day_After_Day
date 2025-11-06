package com.example.day_after_day.ui.ViewHolder;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.example.day_after_day.R;
import com.example.day_after_day.logic.model.ApiResponse;
import com.example.day_after_day.logic.model.Discover;

import io.reactivex.rxjava3.annotations.NonNull;


class EmptyViewHolder extends RecyclerView.ViewHolder {
        public EmptyViewHolder(View view) {
            super(view);
        }
    }


/**
     * RecyclerView帮助类，获取通用ViewHolder或ItemViewType。
     */
     public  class RecyclerViewHelp {

    // 定义常量
    public static final int UNKNOWN = -1;
    public static final int TEXT_CARD_HEADER5 = 1;

    public static final int VIDEO_SMALL_CARD = 2;

    public static final int FOLLOW_CARD = 3;
    public static final int FOLLOW_CARD_DIS = 4;
    public static final int FOLLOW_CARD_Detail = 5;

    private RecyclerViewHelp() {
        // 工具类，私有构造
    }

    public static RecyclerView.ViewHolder getViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        switch (viewType) {

            case TEXT_CARD_HEADER5:
                View header5View = inflater.inflate(R.layout.item_text_card_five, parent, false);
                return new TextCardViewHeader5ViewHolder(header5View);

            case VIDEO_SMALL_CARD:
                View videoSmallCardView = inflater.inflate(R.layout.item_video_small_card_type, parent, false);
                return new VideoSmallCardViewHolder(videoSmallCardView);

            case FOLLOW_CARD:
                View followCardView = inflater.inflate(R.layout.item_follow_card_type, parent, false);
                return new FollowCardViewHolder(followCardView);
            case FOLLOW_CARD_DIS:
                View followCardView_dis = inflater.inflate(R.layout.item_discover_card_follow_type, parent, false);
                return new FollowCardViewHolder_dis(followCardView_dis);
            case FOLLOW_CARD_Detail:
                View followCardView_detail = inflater.inflate(R.layout.item_detail, parent, false);
                return new FollowCardViewHolder_Detail(followCardView_detail);


            default:
                return new EmptyViewHolder(new View(parent.getContext()));
        }
    }

    public static int getItemViewType(String type, String dataType) {
        switch (type) {

            case "videoSmallCard":
                if ("VideoBeanForClient".equals(dataType)) {
                    return VIDEO_SMALL_CARD;
                }
                break;

            case "followCard":
                if ("FollowCard".equals(dataType)) {
                    return FOLLOW_CARD;
                }
                break;
        }
        return UNKNOWN;
    }

    private static int getTextCardType(String type) {
        switch (type) {
            case "header5":
                return TEXT_CARD_HEADER5;
            default:
                return UNKNOWN;
        }
    }

    public static int getItemViewType(ApiResponse.ItemList item) {
        if ("textCard".equals(item.getType())) {
            return getTextCardType(item.getData().getType());
        } else {
            return getItemViewType(item.getType(), item.getData().getDataType());
           }
         }
    public static int getItemViewType(Discover.Item item) {

      if ("communityColumnsCard".equals(item.getType())) {
            if (item.getData().getDataType() != null && "FollowCard".equals(item.getData().getDataType())) {
                return FOLLOW_CARD_DIS;
            }
        }
      return -1;
    }

    }
