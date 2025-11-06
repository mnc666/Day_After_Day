package com.example.day_after_day.util;

public class TimeUtil {
    public static String conversionVideoDuration(int duration) {
        int minutes = duration / 60;
        int seconds = duration % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
}
