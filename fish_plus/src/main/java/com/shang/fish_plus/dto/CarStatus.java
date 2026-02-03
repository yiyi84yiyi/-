package com.shang.fish_plus.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CarStatus {
    /**
     * 小车是否在线
     */
    private Boolean online;

    /**
     * 当前是否在执行任务
     */
    private Boolean running;

    /**
     * 剩余料仓百分比
     */
    private Integer feedPercent;

    /**
     * 最近一次心跳时间
     */
    private LocalDateTime lastHeartbeatTime;
}
