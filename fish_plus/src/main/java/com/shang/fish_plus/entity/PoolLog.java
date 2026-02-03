package com.shang.fish_plus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("pool_log")
public class PoolLog {

    @TableId(value = "pool_id", type = IdType.AUTO)
    private Integer poolId;

    private String poolDetailedId;
    private String poolDetailedName;

    private String fishId;
    private String fishName;

    private String feedId;
    private String feedName;

    private LocalDateTime createdAt;
    private LocalDateTime periodStart;
    private LocalDateTime periodEnd;

    private Integer poolStatus;
}