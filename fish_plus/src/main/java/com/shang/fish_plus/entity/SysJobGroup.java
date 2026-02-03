package com.shang.fish_plus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("sys_job_group")
public class SysJobGroup {
    @TableId(type = IdType.ASSIGN_ID)
    private String id;
    private String appName;
    private String title;
    private String addressType;
    private String addressList;
    private String onlineStatus;
    private String isDeleted;
    private String createBy;
    private String createUser;
    private String createDept;
    private String createOrganization;
    private LocalDateTime createDate;
    private String updateBy;
    private LocalDateTime updateDate;
    private String remarks;
}
