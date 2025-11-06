package com.example.day_after_day.ui.Adapter;

import static com.bumptech.glide.util.Util.getSnapshot;
import static com.example.day_after_day.util.ImagDo.dp2px;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.example.day_after_day.MyApplication;
import com.example.day_after_day.R;
import com.example.day_after_day.logic.model.ApiResponse;
import com.example.day_after_day.logic.model.Discover;
import com.example.day_after_day.ui.HomeFragment.DetailActivity;
import com.example.day_after_day.ui.HomeFragment.DiscoverFragment;
import com.example.day_after_day.ui.ViewHolder.FollowCardViewHolder;
import com.example.day_after_day.ui.ViewHolder.FollowCardViewHolder_dis;
import com.example.day_after_day.ui.ViewHolder.RecyclerViewHelp;
import com.example.day_after_day.util.ImagDo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DiscoverAdapter extends PagingDataAdapter<Discover.Item, RecyclerView.ViewHolder> {
    private  static int middleSpace =dp2px(3f);
    private static  int bothSideSpace = MyApplication.getContext().getResources().getDimensionPixelOffset(R.dimen.listSpaceSize);
    //避免数据重复
    private static final DiffUtil.ItemCallback<Discover.Item> DIFF_callback = new DiffUtil.ItemCallback<Discover.Item>() {
       @Override
        public boolean areItemsTheSame(@NonNull Discover.Item oldItem, @NonNull Discover.Item newItem) {
            return oldItem.getId() == newItem.getId();
        }
        @SuppressLint("DiffUtilEquals")
        @Override
        public boolean areContentsTheSame(@NonNull Discover.Item oldItem, @NonNull Discover.Item newItem) {
            return oldItem.equals(newItem);
        }
    };
    private DiscoverFragment fragment;
    public DiscoverAdapter(DiscoverFragment discoverFragment){
        super(DIFF_callback);
        this.fragment = discoverFragment;
    }
    @Override
    public int getItemViewType(int position){
        Discover.Item item = getItem(position);
        return item !=null ? RecyclerViewHelp.getItemViewType(item) :0;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return RecyclerViewHelp.getViewHolder(parent,viewType);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
       Discover.Item item = getItem(position);
        Log.d("Main3","数据来了，开始"+item.getData().getDataType());
       if(item==null) return;
       if(holder instanceof FollowCardViewHolder_dis){
           Log.d("Main3","数据来了，继续");
           bindFollowViewHolder((FollowCardViewHolder_dis) holder,item);
       }else{
           holder.itemView.setVisibility(View.GONE);
       }
    }
    private void bindFollowViewHolder(FollowCardViewHolder_dis holder,Discover.Item item){
        Log.d("Main3","数据来了，快了");
        //初始隐藏视图
        holder.tvChoiceness.setVisibility(View.GONE);
        holder.ivPlay.setVisibility(View.GONE);
        holder.ivLayers.setVisibility(View.GONE);
       //处理头像显示——圆形或普通头像
        String iconType = item.getData().getHeader() !=null ? item.getData().getHeader().getIconType():"";
        if("round".equals(iconType!=null?iconType.trim():"")){
            //显示圆形图像
            holder.ivAvatar.setVisibility(View.INVISIBLE);
            holder.ivRoundAvatar.setVisibility(View.VISIBLE);
            ImagDo.load(holder.ivRoundAvatar,item.getData().getContent().getData().getOwner().getAvatar(),4f);
        }else {
            //普通头像
            holder.ivAvatar.setVisibility(View.VISIBLE);
            holder.ivRoundAvatar.setVisibility(View.GONE);
            ImagDo.load(holder.ivAvatar,item.getData().getContent().getData().getOwner().getAvatar(),4f);
        }
      //设置背景图片及计算尺寸
        int imageHeight = calculateImageHeight(item.getData().getContent().getData().getWidth(),
                item.getData().getContent().getData().getHeight());
        //  // 方法1：直接创建新的 LayoutParams
        ViewGroup.LayoutParams params = holder.ivBgPicture.getLayoutParams();
            params.width = getMaxImageWidth();
            params.height = imageHeight;

        holder.ivBgPicture.setLayoutParams(params);
        holder.ivBgPicture .requestLayout(); // 确保刷新布局


        ImagDo.load(holder.ivBgPicture,item.getData().getContent().getData().getCover().getFeed(),4f);

        //设置背景收藏数量及图标
        holder.tvCollectionCount.setText(String.valueOf(item.getData().getContent().getData()
                .getConsumption().getCollectionCount()));

        //设置描述和昵称
        holder.tvDescription.setText(item.getData().getContent().getData().getDescription());
        holder.tvNickName.setText(item.getData().getContent().getData().getOwner().getNickname());

        //处理不同内容的点击事件
        if ("video".equals(item.getData().getContent().getType())) {
            // 视频类型：显示播放按钮
            holder.ivPlay.setVisibility(View.VISIBLE);
            // 假设有具体的类型，比如 CommunityItem
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    List<Discover.Item> filteredItems = new ArrayList<>();
                    // 过滤出同类型项目用于详情页展示
                    for (Discover.Item snapshotItem : snapshot()) {
                        if (snapshotItem != null &&
                                "communityColumnsCard".equals(snapshotItem.getType()) &&
                                "FollowCard".equals(snapshotItem.getData().getDataType())) {
                            filteredItems.add(snapshotItem);
                        }
                    }

                   DetailActivity.start(fragment.getActivity(), filteredItems, item);
                }
            });

        } else if ("ugcPicture".equals(item.getData().getContent().getType())) {
            // 图片类型：多图显示层叠图标
            if (item.getData().getContent().getData().getUrls() != null && !item.getData().getContent().getData().getUrls().isEmpty() && item.getData().getContent().getData().getUrls().size() > 1) {
                holder.ivLayers.setVisibility(View.VISIBLE);
            }
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    List<Discover.Item> filteredItems = new ArrayList<>();
                    // 过滤出同类型项目用于详情页展示
                    for (Discover.Item snapshotItem : snapshot()) {
                        if (snapshotItem != null &&
                                "communityColumnsCard".equals(snapshotItem.getType()) &&
                                "FollowCard".equals(snapshotItem.getData().getDataType())) {
                            filteredItems.add(snapshotItem);
                        }
                    }
                    DetailActivity.start(fragment.getActivity(), filteredItems, item);
                }
            });
        }
    }
    //根据屏幕比例计算图片高度
    private int calculateImageHeight(int orignalWidth,int orignalHeight){
        //服务器异常处理
        if(orignalWidth==0 || orignalHeight==0){
            return getMaxImageWidth();
        }
        //按比例计算高度
        return getMaxImageWidth()*orignalHeight/orignalWidth;
    }
    //加载布局视图
    private View inflater(ViewGroup parent,int layoutRes){
        return View.inflate(parent.getContext(),layoutRes,null);
    }
    //处理瀑布流布局的间距
    public static class ItemDecoration extends  RecyclerView.ItemDecoration{
        private  DiscoverFragment fragment;
        public  ItemDecoration(DiscoverFragment fragment){
            this.fragment = fragment;
        }
        //获取项目偏移量，outRect 偏移矩形，view 视图，parent 父容器，state 状态
        @Override
        public void getItemOffsets(@NonNull Rect outRect,@NonNull View view,@NonNull RecyclerView parent,
                                   @NonNull RecyclerView.State state){
            StaggeredGridLayoutManager.LayoutParams layoutPara = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
            int spenIndex = layoutPara.getSpanIndex();
            //统一顶部间距
            outRect.top =  MyApplication.getContext().getResources().getDimensionPixelOffset(R.dimen.listSpaceSize);;
            //根据列索引设置左右间距
            if(spenIndex==0){
                //左列：左边距为两侧间距，右边距为中间间距
                outRect.left =  bothSideSpace;
                outRect.right = middleSpace;
            }else{
                outRect.right = bothSideSpace;
                outRect.left = middleSpace;
            }
        }
    }
    /**
     * 计算图片最大宽度
     * 根据屏幕宽度和间距计算每列图片的最大显示宽度
     *
     * @return 图片最大宽度（像素）
     */
    public int getMaxImageWidth() {
        // 获取窗口管理器
        WindowManager windowManager = (WindowManager) MyApplication.getContext().getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics metrics = new DisplayMetrics();

        // 获取屏幕显示指标
        if (windowManager != null && windowManager.getDefaultDisplay() != null) {
            windowManager.getDefaultDisplay().getMetrics(metrics);
        }

        // 计算屏幕列宽
        int columnWidth = metrics.widthPixels;

        // 计算图片宽度：屏幕宽度减去左右边距和中间间距后平分两列
        // 公式：(屏幕总宽度 - (两侧间距×2 + 中间间距×2)) ÷ 2
        return (columnWidth - ((bothSideSpace * 2) + (middleSpace * 2))) / 2;
    }

}

