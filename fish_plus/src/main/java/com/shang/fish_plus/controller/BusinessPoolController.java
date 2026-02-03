package com.shang.fish_plus.controller;

import com.shang.fish_plus.service.PoolService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 业务池控制器（下发任务、停止每日投喂）
 * 参考fish项目风格
 */
@Slf4j
@RestController
@RequestMapping({"/api/business/PoolController", "/business/PoolController"})
public class BusinessPoolController {

    @Autowired
    private PoolService poolService;

    /**
     * 批量下发任务
     * POST /business/PoolController/batchInsert
     */
    @PostMapping("/batchInsert")
    public Map<String, Object> batchInsert(@RequestBody List<Map<String, Object>> poolList) {
        Map<String, Object> result = new HashMap<>();
        try {
            com.shang.fish_plus.common.Result<Object> serviceResult = poolService.batchDispatchTasks(poolList);
            if (serviceResult.getCode() == 200) {
                Object data = serviceResult.getData();
                if (data instanceof Map) {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> dataMap = (Map<String, Object>) data;
                    result.put("success", dataMap.getOrDefault("success", true));
                    result.put("message", dataMap.getOrDefault("message", "下发成功"));
                } else {
                    result.put("success", true);
                    result.put("message", "下发成功");
                }
            } else {
                result.put("success", false);
                result.put("message", serviceResult.getMessage());
            }
        } catch (Exception e) {
            log.error("批量下发任务失败", e);
            result.put("success", false);
            result.put("message", "系统异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 停止每日投喂
     * POST /business/PoolController/stopDailyFeed
     */
    @PostMapping("/stopDailyFeed")
    public Map<String, Object> stopDailyFeed(@RequestBody Map<String, Object> request) {
        Map<String, Object> result = new HashMap<>();
        try {
            com.shang.fish_plus.common.Result<Object> serviceResult = poolService.stopDailyFeed(request);
            if (serviceResult.getCode() == 200) {
                result.put("success", true);
                result.put("code", 200);
            } else {
                result.put("success", false);
                result.put("message", serviceResult.getMessage());
            }
        } catch (Exception e) {
            log.error("停止每日投喂失败", e);
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }
}