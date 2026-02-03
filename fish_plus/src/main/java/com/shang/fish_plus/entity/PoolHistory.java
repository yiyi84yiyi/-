package com.shang.fish_plus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("pool_history")
public class PoolHistory {
    @TableId(type = IdType.AUTO)
    private Integer id;

    private String poolDetailedId;

    private BigDecimal feedWeight;

    private LocalDateTime feedTime;

    private Integer isPublish;
    private Integer isDailyFeed;
}
