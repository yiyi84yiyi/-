package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.entity.SysJobLog;
import com.shang.fish_plus.mapper.SysJobLogMapper;
import com.shang.fish_plus.service.SysJobLogService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping({"/job/jobLog", "/api/job/jobLog"})
public class SysJobLogController {
    @Resource
    private SysJobLogService sysJobLogService;

    @GetMapping("/page")
    public Result<Object> page(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String jobId) {
        return Result.success(sysJobLogService.findPage(current, size, jobId));
    }

    @GetMapping("/list")
    public Result<Object> list(@RequestParam(required = false) String jobId) {
        List<SysJobLog> list = sysJobLogService.list(jobId);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Object> save(@RequestBody SysJobLog log) {
        SysJobLog saved = sysJobLogService.save(log);
        return saved != null ? Result.success(saved) : Result.error("保存失败");
    }

    @PostMapping("/update")
    public Result<Object> update(@RequestBody SysJobLog log) {
        SysJobLog updated = sysJobLogService.update(log);
        return updated != null ? Result.success(updated) : Result.error("更新失败");
    }

    @PostMapping("/delete")
    public Result<Object> delete(@RequestBody SysJobLog log) {
        boolean ok = sysJobLogService.delete(log);
        return ok ? Result.success("删除成功") : Result.error("删除失败");
    }
}
