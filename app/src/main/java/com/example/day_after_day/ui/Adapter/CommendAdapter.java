package com.example.day_after_day.ui.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.example.day_after_day.logic.model.ApiResponse;
import com.example.day_after_day.logic.model.P_VideoData;
import com.example.day_after_day.ui.HomeFragment.VideoDetailActivity;
import com.example.day_after_day.ui.ViewHolder.FollowCardViewHolder;
import com.example.day_after_day.ui.ViewHolder.RecyclerViewHelp;
import com.example.day_after_day.ui.ViewHolder.TextCardViewHeader5ViewHolder;
import com.example.day_after_day.ui.ViewHolder.VideoSmallCardViewHolder;
import com.example.day_after_day.util.ImagDo;
import com.example.day_after_day.util.TimeUtil;

import io.reactivex.rxjava3.annotations.NonNull;
import androidx.paging.PagingDataAdapter;

// CommendAdapter.java
public class CommendAdapter extends PagingDataAdapter<ApiResponse.ItemList, RecyclerView.ViewHolder> {
     //避免重复数据
    private static final DiffUtil.ItemCallback<ApiResponse.ItemList> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<ApiResponse.ItemList>() {
                @Override
                public boolean areItemsTheSame(@NonNull ApiResponse.ItemList oldItem, @NonNull ApiResponse.ItemList newItem) {
                    return oldItem.getId() == newItem.getId();
                }

                @SuppressLint("DiffUtilEquals")
                @Override
                public boolean areContentsTheSame(@NonNull ApiResponse.ItemList oldItem, @NonNull ApiResponse.ItemList newItem) {
                    return oldItem.equals(newItem);
                }
            };

    private final Fragment fragment;

    public CommendAdapter(Fragment fragment) {
        super(DIFF_CALLBACK);
        this.fragment = fragment;
    }


    @Override
    public int getItemViewType(int position) {
        ApiResponse.ItemList item = getItem(position);
        return item != null ? RecyclerViewHelp.getItemViewType(item) : 0;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return RecyclerViewHelp.getViewHolder(parent, viewType);
    }


    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ApiResponse.ItemList item = getItem(position);
        if (item == null) return;
        //instanceof 是 Java 中用来安全地判断对象类型的关键字，防止类型转换时出错。
        //nstanceof 是 Java 中的一个二元运算符，用来判断一个对象是否是某个类（或其子类）的实例，或者是否实现了某个接口。
        // 根据ViewHolder类型绑定数据
        if (holder instanceof FollowCardViewHolder)
            bindFollowCardViewHolder((FollowCardViewHolder) holder, item);
          else if (holder instanceof VideoSmallCardViewHolder) {
            bindVideoSmallCardViewHolder((VideoSmallCardViewHolder) holder, item);
        } else if (holder instanceof  TextCardViewHeader5ViewHolder) {
            bindTextCardViewHeader5((TextCardViewHeader5ViewHolder) holder,item);
        }
        // 其他ViewHolder类型的绑定...
    }


    private void bindTextCardViewHeader5(TextCardViewHeader5ViewHolder holder, ApiResponse.ItemList item) {
        holder.tvTitle5.setText(item.getData().getText());

        if (item.getData().getText() != null) {
            holder.ivInto5.setVisibility(View.VISIBLE);
        } else {
            holder.ivInto5.setVisibility(View.GONE);
        }
    }


    private void bindFollowCardViewHolder(FollowCardViewHolder holder, ApiResponse.ItemList item) {
        ApiResponse.Data data = item.getData();

        // 加载图片
         ImagDo.load(holder.ivVideo, data.getContent().getData().getCover().getFeed(), 4f);
        ImagDo.load(holder.ivAvatar, data.getHeader().getIcon(),4f);

        // 设置文本
        holder.tvVideoDuration.setText( TimeUtil.conversionVideoDuration(data.getContent().getData().getDuration()));
        holder.tvDescription.setText(data.getHeader().getDescription());
        holder.tvTitle.setText(data.getHeader().getTitle());

        // 设置点击事件
        holder.itemView.setOnClickListener(v -> {
            /*
            Log.d("Main3","有没有数据,111."+data.getDataType()
                    +"   222."+data.getHeader().getId()+"   333."+
                    data.getHeader().getTitle()+"   444."+data.getHeader().getDescription()+"   555."+
                    data.getContent().getData().getCategory()+"   666."+data.getContent().getData().getAuthor().getName()+"   777."+data.getContent().getData().getPlayUrl()+
                    "   888."+data.getHeader().getIcon()+"   999."+data.getContent().getData().getDuration());

*/
            P_VideoData videodata = new P_VideoData(data.getDataType(),data.getHeader().getId(),
                    data.getHeader().getTitle(),data.getHeader().getDescription(),
                    data.getContent().getData().getCategory(),data.getContent().getData().getAuthor().getName(),
                    data.getContent().getData().getPlayUrl(), data.getHeader().getIcon(),
                    data.getContent().getData().getDuration());
            Context context = v.getContext();
            VideoDetailActivity.start(context,videodata);
        });
    }



    private void bindVideoSmallCardViewHolder(VideoSmallCardViewHolder holder, ApiResponse.ItemList item) {
        ApiResponse.Data data = item.getData();

       ImagDo.load(holder.ivPicture, data.getCover().getFeed(), 4f);

        // 设置分类描述
        String description = data.getLibrary().equals("DAILY")
                ? "#" + data.getCategory() + " / 精选"
                : "#" + data.getCategory();

       holder.tvDescription.setText(description);

       holder.tvTitle.setText(data.getTitle());
       holder.tvVideoDuration.setText(TimeUtil.conversionVideoDuration(data.getDuration()));

        holder.itemView.setOnClickListener(v -> {
            P_VideoData videodata = new P_VideoData(data.getDataType(),data.getId(),
                    data.getTitle(),data.getDescription(),
                    data.getCategory(),data.getAuthor().getName(),
                    data.getPlayUrl(), data.getAuthor().getIcon(),
                    data.getDuration());
            Context context = v.getContext();
            VideoDetailActivity.start(context,videodata);
        });
    }
}
