package com.example.day_after_day.ui.Adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.day_after_day.R;
import com.example.day_after_day.logic.model.MusicResponse;
import com.example.day_after_day.ui.Music.MuscicActivity;

public class MusicAadapter extends RecyclerView.Adapter<MusicAadapter.ViewHolder> {
    private MusicResponse music;
    private MuscicActivity activity;

    public MusicAadapter() {
    }
    public MusicAadapter(MusicResponse music) {
        this.music = music;
    }
    public void setMusicList(MusicResponse music, MuscicActivity activity){
        this.music =  music;
        this.activity = activity;
        Log.d("Main3","返回数据了lllhhh");
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_video, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MusicResponse.MusicData musicData = music.getData().get(position);
        holder.title.setText(musicData.getTitle());
        holder.singer.setText(musicData.getSinger());
        Log.d("Main3","返回数据了lllhhhonbindview");
        holder.itemView.setOnClickListener(v -> {
            int id = musicData.getN();
            activity.Item(id);
            Log.d("Main3","返回数据了lllggg");
        });
    }

    @Override
    public int getItemCount() {
        return music.getData().size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView title;
        private TextView singer;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.item_title);
            singer = itemView.findViewById(R.id.item_singer);
        }
    }
}