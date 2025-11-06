package com.example.day_after_day.util;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

public class IntentDataHolderUtil {
    // 单例实例
    private static IntentDataHolderUtil instance;

    // 使用WeakReference存储数据，key为String，value为弱引用对象
    private Map<String, WeakReference<Object>> map = new HashMap<>();

    /**
     * 私有构造函数，防止外部实例化
     */
    private IntentDataHolderUtil() {}

    /**
     * 获取单例实例
     * @return IntentDataHolderUtil单例实例
     */
    public static IntentDataHolderUtil getInstance() {
        if (instance == null) {
            synchronized (IntentDataHolderUtil.class) {
                if (instance == null) {
                    instance = new IntentDataHolderUtil();
                }
            }
        }
        return instance;
    }

    /**
     * 存储数据
     * @param key 数据键
     * @param t 数据值，使用弱引用包装
     */
    public void setData(String key, Object t) {
        WeakReference<Object> value = new WeakReference<>(t);
        map.put(key, value);
    }

    /**
     * 获取数据
     * @param key 数据键
     * @param <T> 数据类型
     * @return 数据值，如果不存在或类型转换失败则返回null
     */
    @SuppressWarnings("unchecked")
    public <T> T getData(String key) {
        WeakReference<Object> reference = map.get(key);
        try {
            if (reference != null) {
                return (T) reference.get();
            }
        } catch (Exception e) {
            // 类型转换异常时返回null
            return null;
        }
        return null;
    }

    /**
     * 移除指定键的数据
     * @param key 要移除的数据键
     */
    public void removeData(String key) {
        map.remove(key);
    }

    /**
     * 清除所有数据
     */
    public void clearAll() {
        map.clear();
    }

    /**
     * 获取当前存储的数据数量
     * @return 数据数量
     */
    public int getSize() {
        return map.size();
    }

    /**
     * 检查是否包含指定键
     * @param key 要检查的键
     * @return 如果包含则返回true
     */
    public boolean containsKey(String key) {
        return map.containsKey(key);
    }
}
