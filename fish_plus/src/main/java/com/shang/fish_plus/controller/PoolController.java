package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.entity.PoolLog;
import com.shang.fish_plus.service.PoolService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping({"/api/pool", "/pool"})
public class PoolController {
    @Autowired
    private PoolService poolService;

    @PostMapping("/savePool")
    public Result<String> savePool(@RequestBody PoolLog poolLog){
        try{
            log.info("保存到池塘信息请求:{}",poolLog);
            boolean success = poolService.savePoolLog(poolLog);
            if(success){
                return Result.success("保存成功");
            }
            else {
                return Result.error("保存失败");
            }
        }catch (Exception e){
            log.error("保存池塘信息异常",e);
            return Result.error("保存失败"+e.getMessage());
        }
    }

    @GetMapping("/getPoolList")
    public Result<Object> getPoolList(@RequestParam(required = false) Integer areaId){
        log.info("获取池塘列表请求:{}",areaId);
        return Result.success(poolService.getPoolList(areaId));
    }

    @GetMapping("/poolHistoryConfig")
    public Result<Object> getPoolHistory(
            @RequestParam(required = false) String poolDetailedId,
            @RequestParam(required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(required = false, defaultValue = "15") Integer pageSize){
        log.info("获取池塘历史请求: poolDetailedId={}, pageNum={}, pageSize={}", poolDetailedId, pageNum, pageSize);
        Map<String, Object> result = poolService.getPoolHistoryPage(poolDetailedId, pageNum, pageSize);
        return Result.success(result);
    }

    @GetMapping("/getPoolTaskList")
    public Result<Object> getPoolTaskList(
            @RequestParam(required = false) String poolId,
            @RequestParam(required = false) String startTime,
            @RequestParam(required = false) String endTime){
        log.info("获取池塘任务列表请求: poolId={}, startTime={}, endTime={}", poolId, startTime, endTime);
        List<Map<String, Object>> list = poolService.getFeedingHistoryList(poolId, startTime, endTime);
        return Result.success(list);
    }

    @GetMapping("/areaList")
    public Result<Object> getAreaList() {
        return Result.success(poolService.getAreaList());
    }
}