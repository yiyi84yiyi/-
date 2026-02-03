package com.shang.fish_plus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@TableName("sys_job_log")
public class SysJobLog {
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    private String jobGroup;
    private String jobId;
    private String executorAddress;
    private String executorHandler;
    private String executorParam;
    private String executorShardingParam;
    private Integer executorFailRetryCount;
    private LocalDateTime triggerTime;
    private Integer triggerCode;
    private String triggerMsg;
    private LocalDateTime handleTime;
    private Integer handleCode;
    private String handleMsg;
    private Integer alarmStatus;
}
