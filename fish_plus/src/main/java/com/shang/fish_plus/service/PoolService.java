package com.shang.fish_plus.service;

import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.entity.PoolHistory;
import com.shang.fish_plus.entity.PoolLog;

import java.util.List;
import java.util.Map;

/**
 * 池塘服务接口
 */
public interface PoolService {
    /**
     * 保存池塘日志
     */
    boolean savePoolLog(PoolLog poollog);

    /**
     * 获取池塘列表（根据养殖区ID）
     */
    Object getPoolList(Integer areaId);

    /**
     * 获取池塘历史记录
     */
    List<PoolHistory> getPoolHistory(String poolDetailedId);

    /**
     * 获取池塘任务列表
     */
    List<PoolHistory> getPoolTaskList(String poolId);

    /**
     * 获取养殖区列表
     */
    List<Map<String, Object>> getAreaList();

    // ========== 任务管理相关方法 ==========

    /**
     * 查询所有任务（返回前端需要的格式：下划线字段名）
     */
    List<Map<String, Object>> getAllTasks();

    /**
     * 批量创建任务
     */
    Result<Object> batchCreateTasks(List<Map<String, Object>> tasks);

    /**
     * 更新任务
     */
    Result<Object> updateTask(Map<String, Object> task);

    /**
     * 批量删除任务
     */
    Result<Object> batchDeleteTasks(List<Integer> ids);

    /**
     * 批量下发任务（设置 isPublish=1）
     */
    Result<Object> batchDispatchTasks(List<Map<String, Object>> tasks);

    /**
     * 停止每日投喂（设置 isDailyFeed=0）
     */
    Result<Object> stopDailyFeed(Map<String, Object> param);

    // ========== 修复返回格式的方法 ==========

    /**
     * 获取鱼塘历史（分页格式，供鱼塘信息页面使用）
     */
    Map<String, Object> getPoolHistoryPage(String poolDetailedId, Integer pageNum, Integer pageSize);

    /**
     * 获取投喂历史列表（格式化字段，供历史投喂页面使用）
     */
    List<Map<String, Object>> getFeedingHistoryList(String poolId, String startTime, String endTime);
}