package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.service.PoolService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 池塘历史任务管理控制器
 * 参考fish项目风格
 */
@Slf4j
@RestController
@RequestMapping({"/api/pool-history", "/pool-history"})
public class PoolHistoryController {

    @Autowired
    private PoolService poolService;

    /**
     * 查询所有任务
     * GET /pool-history/all
     */
    @GetMapping("/all")
    public Result<Object> getAllPoolHistory() {
        log.info("查询所有任务");
        List<Map<String, Object>> historyList = poolService.getAllTasks();
        // 为前端准备更清晰的发布状态信息
        for (Map<String, Object> history : historyList) {
            if (history.get("is_publish") == null) {
                history.put("is_publish", 0);
            }
        }
        return Result.success(historyList);
    }

    /**
     * 批量保存任务
     * POST /pool-history/batch
     */
    @PostMapping("/batch")
    public Map<String, Object> batchSavePoolHistory(@RequestBody List<Map<String, Object>> poolHistoryList) {
        Map<String, Object> result = new HashMap<>();
        try {
            Result<Object> serviceResult = poolService.batchCreateTasks(poolHistoryList);
            if (serviceResult.getCode() == 200) {
                result.put("success", true);
            } else {
                result.put("success", false);
                result.put("message", serviceResult.getMessage());
            }
        } catch (Exception e) {
            log.error("批量保存任务失败", e);
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }

    /**
     * 根据ID更新任务
     * POST /pool-history/update
     */
    @PostMapping("/update")
    public Result<Object> updatePoolHistory(@RequestBody Map<String, Object> poolHistory) {
        try {
            log.info("接收到更新请求，数据: {}", poolHistory);
            Result<Object> serviceResult = poolService.updateTask(poolHistory);
            return serviceResult;
        } catch (Exception e) {
            log.error("更新任务失败", e);
            return Result.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 批量删除任务
     * POST /pool-history/batch-delete
     */
    @PostMapping("/batch-delete")
    public Result<Object> batchDeletePoolHistory(@RequestBody Map<String, Object> params) {
        try {
            @SuppressWarnings("unchecked")
            List<Integer> ids = (List<Integer>) params.get("id");
            if (ids == null || ids.isEmpty()) {
                return Result.error("参数错误：id 列表不能为空");
            }

            Result<Object> serviceResult = poolService.batchDeleteTasks(ids);
            return serviceResult;
        } catch (Exception e) {
            log.error("批量删除任务失败", e);
            return Result.error("删除失败: " + e.getMessage());
        }
    }
}