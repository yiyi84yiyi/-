package com.shang.fish_plus.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class AxlePosition {
    /**
     * X 轴位置
     */
    private Double x;

    /**
     * Y 轴位置
     */
    private Double y;

    /**
     * 最近更新时间
     */
    private LocalDateTime updateTime;
}
