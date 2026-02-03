package com.shang.fish_plus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("task_execution_record")
public class TaskExecutionRecord {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String poolId;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private BigDecimal feedingWeight;

    // 你 ALTER 里出现的字段（如果表里确实有）
    private LocalDateTime lastExecTime;

    private LocalDateTime createTime;
}
