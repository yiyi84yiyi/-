package com.shang.fish_plus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("sys_job")
public class SysJob {
    @TableId(type = IdType.ASSIGN_ID)
    private String id;

    private String jobGroup;
    private String jobDesc;
    private String alarmEmail;
    private String scheduleType;
    private String scheduleConf;
    private String misfireStrategy;
    private String executorRouteStrategy;
    private String executorHandler;
    private String executorParam;
    private String executorBlockStrategy;
    private Integer executorTimeout;
    private Integer executorFailRetryCount;
    private String glueType;
    private String glueSource;
    private String glueRemark;
    private LocalDateTime glueUpdateTime;
    private String childJobId;
    private Integer triggerStatus;
    private Long triggerLastTime;
    private Long triggerNextTime;
    private String isDeleted;
    private String createBy;
    private String createUser;
    private String createDept;
    private String createOrganization;
    private LocalDateTime createDate;
    private String updateBy;
    private LocalDateTime updateDate;
    private String remarks;

    /** 执行器名称（联表得到），表中无此列 */
    @TableField(exist = false)
    private String groupName;
}
