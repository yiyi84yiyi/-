package com.shang.fish_plus.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskKeyParam {
    private Integer id;
    private LocalDateTime createTime;
}
