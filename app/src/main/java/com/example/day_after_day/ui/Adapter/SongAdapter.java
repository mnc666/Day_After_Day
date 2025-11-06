package com.example.day_after_day.ui.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.day_after_day.MyApplication;
import com.example.day_after_day.R;
import com.example.day_after_day.logic.dao.Song;
import com.example.day_after_day.ui.ViewModel.SongViewModel;

import java.util.List;

public class SongAdapter extends RecyclerView.Adapter<SongAdapter.ViewHolder> {
    private List<Song> songList;
    private SongViewModel viewModel;
    public SongAdapter(List<Song> songList,SongViewModel viewModel){
        this.songList = songList;
        this.viewModel = viewModel;
    }

    @NonNull
    @Override
    public SongAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_song,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SongAdapter.ViewHolder holder, int position) {
        Song song = songList.get(position);
        Glide.with(MyApplication.getContext()).load(song.cover).into(holder.imageView);
        holder.imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              Song  songl = songList.get(holder.getAdapterPosition());
                // viewModel.setViewModel(songl);
            }
        });

    }

    @Override
    public int getItemCount() {
        return songList.size();
    }
    static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView imageView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.song_cover);
        }
    }

}
