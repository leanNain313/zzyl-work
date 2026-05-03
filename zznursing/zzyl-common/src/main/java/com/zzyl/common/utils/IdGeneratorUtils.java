package com.zzyl.common.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 16位编号生成工具类
 * 前12位：当前时间（年月日时分秒）
 * 后4位：从1开始递增的数字（0001-9999）
 */
public class IdGeneratorUtils {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyMMddHHmmss");
    
    // 使用AtomicInteger保证线程安全
    private static final AtomicInteger counter = new AtomicInteger(1);
    
    // 上一次生成编号的时间戳，用于检测是否需要重置计数器
    private static volatile String lastTimestamp = "";

    /**
     * 生成16位编号
     * @return 16位编号字符串
     */
    public static synchronized String generateId() {
        String currentTimestamp = LocalDateTime.now().format(DATE_TIME_FORMATTER);
        
        // 如果时间戳发生变化，重置计数器
        if (!currentTimestamp.equals(lastTimestamp)) {
            counter.set(1);
            lastTimestamp = currentTimestamp;
        }
        
        // 获取当前计数值并递增
        int currentValue = counter.getAndIncrement();
        
        // 确保计数器不超过9999，如果超过则等待到下一秒
        if (currentValue > 9999) {
            // 等待1秒再生成
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            // 重新初始化
            counter.set(1);
            lastTimestamp = LocalDateTime.now().format(DATE_TIME_FORMATTER);
            currentValue = counter.getAndIncrement();
        }
        
        // 格式化后4位，不足4位前面补0
        String counterStr = String.format("%04d", currentValue);
        
        return currentTimestamp + counterStr;
    }

    /**
     * 获取当前计数器值（仅用于测试）
     * @return 当前计数器值
     */
    public static int getCurrentCounterValue() {
        return counter.get();
    }

    /**
     * 重置计数器（仅用于测试）
     */
    public static void resetCounter() {
        counter.set(1);
        lastTimestamp = "";
    }
}