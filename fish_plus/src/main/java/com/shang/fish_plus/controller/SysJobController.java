package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.entity.SysJob;
import com.shang.fish_plus.service.SysJobService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping({"/job/job", "/api/job/job"})
public class SysJobController {

    @Resource
    private SysJobService sysJobService;

    @GetMapping("/page")
    public Result<Object> page(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String jobDesc,
            @RequestParam(required = false) String jobGroup) {
        return Result.success(sysJobService.findPage(current, size, jobDesc, jobGroup));
    }

    @GetMapping("/list")
    public Result<Object> list() {
        List<SysJob> list = sysJobService.list();
        return Result.success(list);
    }

    @GetMapping("/get")
    public Result<Object> get(@RequestParam String id) {
        SysJob job = sysJobService.get(id);
        return job != null ? Result.success(job) : Result.error("任务不存在");
    }

    @PostMapping("/save")
    public Result<Object> save(@RequestBody SysJob job) {
        SysJob saved = sysJobService.save(job);
        return saved != null ? Result.success(saved) : Result.error("保存失败");
    }

    @PostMapping("/update")
    public Result<Object> update(@RequestBody SysJob job) {
        SysJob updated = sysJobService.update(job);
        return updated != null ? Result.success(updated) : Result.error("更新失败");
    }

    @PostMapping("/delete")
    public Result<Object> delete(@RequestBody SysJob job) {
        boolean ok = sysJobService.delete(job);
        return ok ? Result.success("删除成功") : Result.error("删除失败");
    }

    @PostMapping("/trigger")
    public Result<Object> trigger(@RequestBody SysJob job) {
        sysJobService.trigger(job);
        return Result.success();
    }

    @PostMapping("/start")
    public Result<Object> start(@RequestBody SysJob job) {
        boolean ok = sysJobService.start(job);
        return ok ? Result.success() : Result.error("启动失败");
    }

    @PostMapping("/stop")
    public Result<Object> stop(@RequestBody SysJob job) {
        boolean ok = sysJobService.stop(job);
        return ok ? Result.success() : Result.error("停止失败");
    }
}
