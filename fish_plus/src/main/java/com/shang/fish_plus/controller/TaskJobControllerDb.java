package com.shang.fish_plus.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.dto.TaskKeyParam;
import com.shang.fish_plus.entity.TaskExecutionRecord;
import com.shang.fish_plus.mapper.TaskExecutionRecordMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping({"/job/record", "/api/job/record"})
public class TaskJobControllerDb {
    private final TaskExecutionRecordMapper mapper;

    public TaskJobControllerDb(TaskExecutionRecordMapper mapper) {
        this.mapper = mapper;
    }

    @PostMapping("/save")
    public Result<Object> save(@RequestBody TaskExecutionRecord record) {
        if (record.getCreateTime() == null) record.setCreateTime(LocalDateTime.now());
        return mapper.insert(record) > 0 ? Result.success("保存成功") : Result.error("保存失败");
    }

    @GetMapping("/list")
    public Result<Object> list() {
        LambdaQueryWrapper<TaskExecutionRecord> qw = new LambdaQueryWrapper<>();
        qw.orderByDesc(TaskExecutionRecord::getCreateTime);
        List<TaskExecutionRecord> list = mapper.selectList(qw);
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<Object> page(@RequestParam(defaultValue = "1") Integer current,
                               @RequestParam(defaultValue = "10") Integer size) {
        Page<TaskExecutionRecord> page = new Page<>(current, size);
        LambdaQueryWrapper<TaskExecutionRecord> qw = new LambdaQueryWrapper<>();
        qw.orderByDesc(TaskExecutionRecord::getCreateTime);
        return Result.success(mapper.selectPage(page, qw));
    }

    @PostMapping("/delete")
    public Result<Object> delete(@RequestBody TaskKeyParam param) {
        LambdaQueryWrapper<TaskExecutionRecord> qw = new LambdaQueryWrapper<>();
        qw.eq(TaskExecutionRecord::getId, param.getId())
                .eq(TaskExecutionRecord::getCreateTime, param.getCreateTime());
        return mapper.delete(qw) > 0 ? Result.success("删除成功") : Result.error("删除失败");
    }
}
