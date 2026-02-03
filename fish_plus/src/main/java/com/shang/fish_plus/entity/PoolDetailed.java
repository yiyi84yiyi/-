package com.shang.fish_plus.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("pool_detailed")
public class PoolDetailed {
    @TableId
    private String poolDetailedId;
    private String name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}