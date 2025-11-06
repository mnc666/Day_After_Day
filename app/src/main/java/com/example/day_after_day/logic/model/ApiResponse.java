package com.example.day_after_day.logic.model;

import android.icu.text.CaseMap;
import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class ApiResponse extends Model {
    private List<ItemList> itemList;
    private int count;
    private String nextPageUrl;
    private boolean adExist;

    // getters and setters
    public List<ItemList> getItemList() { return itemList; }
    public void setItemList(List<ItemList> itemList) { this.itemList = itemList; }
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }
    public String getNextPageUrl() { return nextPageUrl; }
    public void setNextPageUrl(String nextPageUrl) { this.nextPageUrl = nextPageUrl; }
    public boolean isAdExist() { return adExist; }
    public void setAdExist(boolean adExist) { this.adExist = adExist; }

    public static class ItemList {
        private String type;
        private Data data;
        private int id;
        private int adIndex;
        private VideoData videoData;

        // getters and setters
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public Data getData() { return data; }
        public VideoData getvideodata() {return videoData;}
        public void  setVideoData(VideoData videoData){this.videoData = videoData;}
        public void setData(Data data) { this.data = data; }
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public int getAdIndex() { return adIndex; }
        public void setAdIndex(int adIndex) { this.adIndex = adIndex; }
    }

    public static class Data {
        private String dataType;
        private String text;
        private String type;
        private Header header;
        private Content content;
        private List<ItemList> itemList;
        private int count;
        private VideoData videoData;
        private Cover cover;
        private Author author;
        private String description;
        private String title;
        private int duration;
        private String category;
        private String library;
        private String playUrl;
        private int id;
        public int getId(){return  id;}
        public void setId(int id){this.id =id;}
        public String getPlayUrl() { return playUrl; }
        public void setPlayUrl(String playUrl) { this.playUrl = playUrl; }
        public String getLibrary(){return  library;}
        public void setLibrary(String library){this.library = library;}
        public String getCategory(){return  category;}
        public void setCategory(String category){this.category = category;}
        public int getDuration() { return duration; }
        public void setDuration(int duration) { this.duration = duration; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public Author getAuthor(){return author;}
        public  void setAuthor(Author author){ this.author = author;}
        public Cover getCover(){return  cover;}
        public void  setCover(Cover cover) {this.cover = cover;}

        public VideoData getVideoData() { return videoData; }
        public void setVideoData(VideoData videoData) { this.videoData = videoData; }

        // getters and setters
        public String getDataType() { return dataType; }
        public void setDataType(String dataType) { this.dataType = dataType; }
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public Header getHeader() { return header; }
        public void setHeader(Header header) { this.header = header; }
        public Content getContent() { return content; }
        public void setContent(Content content) { this.content = content; }
        public List<ItemList> getItemList() { return itemList; }
        public void setItemList(List<ItemList> itemList) { this.itemList = itemList; }
        public int getCount() { return count; }
        public void setCount(int count) { this.count = count; }
    }

    public static class Header {
        private int id;
        private String title;
        private String icon;
        private String description;

        // getters and setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    public static class Content {
        private String type;
        private VideoData data;

        // getters and setters
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public VideoData getData() { return data; }
        public void setData(VideoData data) { this.data = data; }
    }

    public static class VideoData {
        private String dataType;
        private int id;
        private String title;
        private String description;
        private String category;
        private Author author;
        private Cover cover;
        private String playUrl;
        private int duration;
        private Consumption consumption;
        private List<Tag> tags;

        // getters and setters
        public String getDataType() { return dataType; }
        public void setDataType(String dataType) { this.dataType = dataType; }
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public Author getAuthor() { return author; }
        public void setAuthor(Author author) { this.author = author; }
        public Cover getCover() { return cover; }
        public void setCover(Cover cover) { this.cover = cover; }
        public String getPlayUrl() { return playUrl; }
        public void setPlayUrl(String playUrl) { this.playUrl = playUrl; }
        public int getDuration() { return duration; }
        public void setDuration(int duration) { this.duration = duration; }
        public Consumption getConsumption() { return consumption; }
        public void setConsumption(Consumption consumption) { this.consumption = consumption; }
        public List<Tag> getTags() { return tags; }
        public void setTags(List<Tag> tags) { this.tags = tags; }
    }

    public static class Author {
        private int id;
        private String name;
        private String icon;
        private String description;

        // getters and setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getIcon() { return icon; }
        public void setIcon(String icon) { this.icon = icon; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    public static class Cover {
        private String feed;
        private String detail;
        private String blurred;

        // getters and setters
        public String getFeed() { return feed; }
        public void setFeed(String feed) { this.feed = feed; }
        public String getDetail() { return detail; }
        public void setDetail(String detail) { this.detail = detail; }
        public String getBlurred() { return blurred; }
        public void setBlurred(String blurred) { this.blurred = blurred; }
    }

    public static class Consumption {
        private int collectionCount;
        private int shareCount;
        private int replyCount;

        // getters and setters
        public int getCollectionCount() { return collectionCount; }
        public void setCollectionCount(int collectionCount) { this.collectionCount = collectionCount; }
        public int getShareCount() { return shareCount; }
        public void setShareCount(int shareCount) { this.shareCount = shareCount; }
        public int getReplyCount() { return replyCount; }
        public void setReplyCount(int replyCount) { this.replyCount = replyCount; }
    }

    public static class Tag {
        private int id;
        private String name;
        private String actionUrl;

        // getters and setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getActionUrl() { return actionUrl; }
        public void setActionUrl(String actionUrl) { this.actionUrl = actionUrl; }
    }
}