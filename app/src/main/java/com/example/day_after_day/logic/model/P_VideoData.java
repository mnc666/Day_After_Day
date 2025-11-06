package com.example.day_after_day.logic.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class P_VideoData implements Parcelable {
    private String dataType;
    private int id;
    private String title;
    private String description;
    private String category;
    private String authorname;
    private String authorIcon;
    private String playUrl;
    private int duration;

    public P_VideoData() {
    }
    public P_VideoData(String dataType, int id, String title, String description,
                       String category, String author, String playUrl,String authorIcon,
                       int duration){
        this.dataType = dataType;
        this.id = id;
        this.title = title;
        this.description = description;
        this.authorIcon = authorIcon;
        this.category = category;
        this.authorname = author;
        this.playUrl = playUrl;
        this.duration = duration;
    }

    protected P_VideoData(Parcel in) {
        dataType = in.readString();
        id = in.readInt();
        title = in.readString();
        description = in.readString();
        category = in.readString();
        playUrl = in.readString();
        authorname = in.readString();
        authorIcon = in.readString();
        duration = in.readInt();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        //注意顺序，写错了，会数据不对
        dest.writeString(dataType);
        dest.writeInt(id);
        dest.writeString(title);
        dest.writeString(description);
        dest.writeString(category);
        dest.writeString(playUrl);
        dest.writeString(authorname);
        dest.writeString(authorIcon);
        dest.writeInt(duration);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<P_VideoData> CREATOR = new Creator<P_VideoData>() {
        @Override
        public P_VideoData createFromParcel(Parcel in) {
            return new P_VideoData(in);
        }

        @Override
        public P_VideoData[] newArray(int size) {
            return new P_VideoData[size];
        }
    };
    public int getDuration() {
        return duration;
    }

    public String getPlayUrl() {
        return playUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getAuthorname() {
        return authorname;
    }
    public String getDataTypee() {
        return dataType;
    }
    public String getAuthorIcon() {
        return authorIcon;
    }
    public int getId() {
        return id;
    }

}
