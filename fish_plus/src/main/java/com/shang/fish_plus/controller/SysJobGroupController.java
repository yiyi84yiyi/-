package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.entity.SysJobGroup;
import com.shang.fish_plus.service.SysJobGroupService;
import com.shang.fish_plus.service.SysJobService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping({"/job/jobGroup", "/api/job/jobGroup"})
public class SysJobGroupController {
    @Resource
    private SysJobGroupService sysJobGroupService;

    @GetMapping("/page")
    public Result<Object> page(
            @RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String title) {
        return Result.success(sysJobGroupService.findPage(current, size, title));
    }

    @GetMapping("/list")
    public Result<Object> list() {
        List<SysJobGroup> list = sysJobGroupService.list();
        return Result.success(list);
    }

    @GetMapping("/get")
    public Result<Object> get(@RequestParam String id) {
        SysJobGroup group = sysJobGroupService.get(id);
        return group != null ? Result.success(group) : Result.error("执行器不存在");
    }

    @PostMapping("/save")
    public Result<Object> save(@RequestBody SysJobGroup group) {
        SysJobGroup saved = sysJobGroupService.save(group);
        return saved != null ? Result.success(saved) : Result.error("保存失败");
    }

    @PostMapping("/update")
    public Result<Object> update(@RequestBody SysJobGroup group) {
        SysJobGroup updated = sysJobGroupService.update(group);
        return updated != null ? Result.success(updated) : Result.error("更新失败");
    }

    @PostMapping("/delete")
    public Result<Object> delete(@RequestBody SysJobGroup group) {
        boolean ok = sysJobGroupService.delete(group);
        return ok ? Result.success("删除成功") : Result.error("删除失败");
    }
}
