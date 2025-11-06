package com.example.day_after_day.logic.model;

import java.util.List;

public class MusicResponse {
    private int code;
    private List<MusicData> data;

    // 无参构造函数
    public MusicResponse() {
    }

    // 有参构造函数
    public MusicResponse(int code, List<MusicData> data) {
        this.code = code;
        this.data = data;
    }

    // getter和setter方法
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public List<MusicData> getData() {
        return data;
    }

    public void setData(List<MusicData> data) {
        this.data = data;
    }

    // 内部静态类，表示data数组中的每个对象
    public static class MusicData {
        private int n;
        private String title;
        private String singer;

        // 无参构造函数
        public MusicData() {
        }

        // 有参构造函数
        public MusicData(int n, String title, String singer) {
            this.n = n;
            this.title = title;
            this.singer = singer;
        }

        // getter和setter方法
        public int getN() {
            return n;
        }

        public void setN(int n) {
            this.n = n;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getSinger() {
            return singer;
        }

        public void setSinger(String singer) {
            this.singer = singer;
        }

        @Override
        public String toString() {
            return "MusicData{" +
                    "n=" + n +
                    ", title='" + title + '\'' +
                    ", singer='" + singer + '\'' +
                    '}';
        }
    }

    @Override
    public String toString() {
        return "MusicResponse{" +
                "code=" + code +
                ", data=" + data +
                '}';
    }
}
