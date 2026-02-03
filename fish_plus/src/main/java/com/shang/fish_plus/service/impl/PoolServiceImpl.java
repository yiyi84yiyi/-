package com.shang.fish_plus.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.entity.PoolDetailed;
import com.shang.fish_plus.entity.PoolHistory;
import com.shang.fish_plus.entity.PoolLog;
import com.shang.fish_plus.mapper.PoolDetailedMapper;
import com.shang.fish_plus.mapper.PoolHistoryMapper;
import com.shang.fish_plus.mapper.PoolLogMapper;
import com.shang.fish_plus.service.PoolService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 池塘服务实现类
 * 参考fish项目风格，适配fish_plus结构
 */
@Slf4j
@Service
public class PoolServiceImpl implements PoolService {

    private final PoolLogMapper poolLogMapper;
    private final PoolDetailedMapper poolDetailedMapper;
    private final PoolHistoryMapper poolHistoryMapper;

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public PoolServiceImpl(PoolLogMapper poolLogMapper, PoolDetailedMapper poolDetailedMapper, PoolHistoryMapper poolHistoryMapper) {
        this.poolLogMapper = poolLogMapper;
        this.poolDetailedMapper = poolDetailedMapper;
        this.poolHistoryMapper = poolHistoryMapper;
    }

    // ========== 原有方法实现 ==========

    @Override
    public boolean savePoolLog(PoolLog poolLog) {
        if (poolLog == null) {
            return false;
        }
        if (poolLog.getPoolDetailedId() == null || poolLog.getPoolDetailedId().trim().isEmpty()) {
            return false;
        }
        if (poolLog.getCreatedAt() == null) {
            poolLog.setCreatedAt(LocalDateTime.now());
        }
        return poolLogMapper.insert(poolLog) > 0;
    }

    @Override
    public Object getPoolList(Integer areaId) {
        // 1. 从 pool_log 表查询所有记录，按 pool_id 倒序（与 fish 一致，数据来源相同）
        LambdaQueryWrapper<PoolLog> qw = new LambdaQueryWrapper<>();
        qw.orderByDesc(PoolLog::getPoolId);
        List<PoolLog> allLogs = poolLogMapper.selectList(qw);

        // 2. 按 poolDetailedId 分组，只保留每个池塘最新的一条记录（与 fish listAllPoolInfo 一致）
        Map<String, PoolLog> latestMap = new LinkedHashMap<>();
        for (PoolLog log : allLogs) {
            if (log.getPoolDetailedId() != null && !latestMap.containsKey(log.getPoolDetailedId())) {
                latestMap.put(log.getPoolDetailedId(), log);
            }
        }

        // 3. 可选过滤：areaId 为 null 时返回全部（与 fish getPoolList 一致，一组+二组都返回）
        List<PoolLog> filtered = latestMap.values().stream()
                .filter(log -> {
                    if (areaId == null) return true;
                    String poolId = log.getPoolDetailedId();
                    return poolId != null && poolId.startsWith("pool_" + areaId + "_");
                })
                .collect(Collectors.toList());

        // 4. 用 pool_detailed 补全名称（与 fish 一致）
        Map<String, String> detailedNameMap = new HashMap<>();
        List<PoolDetailed> allDetailed = poolDetailedMapper.selectList(null);
        if (allDetailed != null) {
            for (PoolDetailed pd : allDetailed) {
                if (pd.getPoolDetailedId() != null) {
                    detailedNameMap.put(pd.getPoolDetailedId(), pd.getName() != null ? pd.getName() : "");
                }
            }
        }

        Map<String, String> finalNameMap = detailedNameMap;
        // 5. 按 pool_X_Y 排序并转为前端格式
        return filtered.stream()
                .sorted((a, b) -> {
                    String id1 = a.getPoolDetailedId();
                    String id2 = b.getPoolDetailedId();
                    if (id1 == null || id2 == null) return 0;
                    try {
                        String[] p1 = id1.split("_");
                        String[] p2 = id2.split("_");
                        int g1 = Integer.parseInt(p1[1]);
                        int g2 = Integer.parseInt(p2[1]);
                        if (g1 != g2) return Integer.compare(g1, g2);
                        int n1 = Integer.parseInt(p1[2]);
                        int n2 = Integer.parseInt(p2[2]);
                        return Integer.compare(n1, n2);
                    } catch (Exception e) {
                        return id1.compareTo(id2);
                    }
                })
                .map(log -> {
                    String name = log.getPoolDetailedName();
                    if (name == null || name.isEmpty()) {
                        name = finalNameMap.getOrDefault(log.getPoolDetailedId(), "");
                    }
                    Map<String, Object> map = new HashMap<>();
                    map.put("poolDetailedId", log.getPoolDetailedId());
                    map.put("poolDetailedName", name);
                    map.put("name", name);
                    map.put("fishId", log.getFishId());
                    map.put("fishName", log.getFishName());
                    map.put("feedId", log.getFeedId());
                    map.put("feedName", log.getFeedName());
                    map.put("periodStart", log.getPeriodStart() != null ? log.getPeriodStart().format(DATE_TIME_FORMATTER) : null);
                    map.put("periodEnd", log.getPeriodEnd() != null ? log.getPeriodEnd().format(DATE_TIME_FORMATTER) : null);
                    map.put("poolStatus", log.getPoolStatus());
                    map.put("createdAt", log.getCreatedAt() != null ? log.getCreatedAt().format(DATE_TIME_FORMATTER) : null);
                    return map;
                })
                .collect(Collectors.toList());
    }
    @Override
    public List<PoolHistory> getPoolHistory(String poolDetailedId) {
        LambdaQueryWrapper<PoolHistory> qw = new LambdaQueryWrapper<>();

        if (poolDetailedId != null && !poolDetailedId.isBlank()) {
            if (poolDetailedId.contains("%")) {
                String prefix = poolDetailedId.replace("%", "");
                qw.likeRight(PoolHistory::getPoolDetailedId, prefix);
            } else {
                qw.eq(PoolHistory::getPoolDetailedId, poolDetailedId);
            }
        }

        qw.orderByDesc(PoolHistory::getFeedTime);
        return poolHistoryMapper.selectList(qw);
    }

    @Override
    public List<PoolHistory> getPoolTaskList(String poolId) {
        return getPoolHistory(poolId);
    }

    @Override
    public List<Map<String, Object>> getAreaList() {
        // 从 pool_detailed 和 pool_log 两表解析养殖区ID，确保有数据时能显示区列表
        Set<Integer> areaIdSet = new HashSet<>();
        List<PoolDetailed> allPools = poolDetailedMapper.selectList(null);
        if (allPools != null) {
            for (PoolDetailed pool : allPools) {
                Integer areaId = parseAreaIdFromPoolId(pool.getPoolDetailedId());
                if (areaId != null) areaIdSet.add(areaId);
            }
        }
        List<PoolLog> allLogs = poolLogMapper.selectList(null);
        if (allLogs != null) {
            for (PoolLog log : allLogs) {
                Integer areaId = parseAreaIdFromPoolId(log.getPoolDetailedId());
                if (areaId != null) areaIdSet.add(areaId);
            }
        }

        List<Map<String, Object>> list = areaIdSet.stream()
                .sorted()
                .map(areaId -> {
                    Map<String, Object> area = new HashMap<>();
                    area.put("id", areaId);
                    area.put("name", convertToChineseArea(areaId));
                    return area;
                })
                .collect(Collectors.toList());

        return list;
    }

    private Integer parseAreaIdFromPoolId(String poolId) {
        if (poolId == null || !poolId.startsWith("pool_")) return null;
        try {
            String[] parts = poolId.split("_");
            if (parts.length >= 2) return Integer.parseInt(parts[1]);
        } catch (NumberFormatException ignored) { }
        return null;
    }

    /**
     * 将数字转换为中文区名：1->一区, 2->二区, 3->三区...
     */
    private String convertToChineseArea(int areaId) {
        String[] chineseNumbers = {"", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十"};
        if (areaId >= 1 && areaId <= 10) {
            return chineseNumbers[areaId] + "区";
        } else if (areaId > 10 && areaId <= 99) {
            int tens = areaId / 10;
            int ones = areaId % 10;
            if (ones == 0) {
                return (tens == 1 ? "十" : chineseNumbers[tens] + "十") + "区";
            } else {
                return (tens == 1 ? "十" : chineseNumbers[tens] + "十") + chineseNumbers[ones] + "区";
            }
        } else {
            return areaId + "区";
        }
    }

    // ========== 任务管理相关方法实现 ==========

    @Override
    public List<Map<String, Object>> getAllTasks() {
        List<PoolHistory> list = poolHistoryMapper.selectList(null);

        // 转换为前端需要的格式（下划线字段名，参考fish项目）
        return list.stream().map(task -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", task.getId());
            map.put("pool_detailed_id", task.getPoolDetailedId());
            map.put("feed_weight", task.getFeedWeight());
            map.put("feed_time", task.getFeedTime() != null ?
                    task.getFeedTime().format(DATE_TIME_FORMATTER) : null);
            map.put("is_publish", task.getIsPublish() != null ? task.getIsPublish() : 0);
            map.put("is_daily_feed", task.getIsDailyFeed() != null ? task.getIsDailyFeed() : 0);
            return map;
        }).collect(Collectors.toList());
    }

    @Override
    public Result<Object> batchCreateTasks(List<Map<String, Object>> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return Result.error("任务列表不能为空");
        }

        int successCount = 0;
        for (Map<String, Object> taskMap : tasks) {
            try {
                PoolHistory task = new PoolHistory();
                task.setPoolDetailedId((String) taskMap.get("pool_detailed_id"));

                String feedTimeStr = (String) taskMap.get("feed_time");
                if (feedTimeStr != null && !feedTimeStr.isEmpty()) {
                    feedTimeStr = feedTimeStr.replace(" ", "T");
                    task.setFeedTime(LocalDateTime.parse(feedTimeStr));
                }

                Object feedWeightObj = taskMap.get("feed_weight");
                if (feedWeightObj != null) {
                    if (feedWeightObj instanceof Number) {
                        task.setFeedWeight(BigDecimal.valueOf(((Number) feedWeightObj).doubleValue()));
                    } else {
                        task.setFeedWeight(new BigDecimal(feedWeightObj.toString()));
                    }
                }

                Object isDailyFeedObj = taskMap.get("is_daily_feed");
                if (isDailyFeedObj != null) {
                    if (isDailyFeedObj instanceof Number) {
                        task.setIsDailyFeed(((Number) isDailyFeedObj).intValue());
                    } else {
                        task.setIsDailyFeed(Integer.parseInt(isDailyFeedObj.toString()));
                    }
                } else {
                    task.setIsDailyFeed(0);
                }

                task.setIsPublish(0);

                if (poolHistoryMapper.insert(task) > 0) {
                    successCount++;
                }
            } catch (Exception e) {
                log.error("创建任务失败", e);
            }
        }

        if (successCount > 0) {
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("msg", "成功创建 " + successCount + " 条任务");
            return Result.success(result);
        } else {
            return Result.error("创建任务失败");
        }
    }

    @Override
    public Result<Object> updateTask(Map<String, Object> taskMap) {
        try {
            Integer id = (Integer) taskMap.get("id");
            if (id == null) {
                return Result.error("任务ID不能为空");
            }

            PoolHistory task = poolHistoryMapper.selectById(id);
            if (task == null) {
                return Result.error("任务不存在");
            }

            if (taskMap.containsKey("pool_detailed_id")) {
                task.setPoolDetailedId((String) taskMap.get("pool_detailed_id"));
            }

            if (taskMap.containsKey("feed_time")) {
                String feedTimeStr = (String) taskMap.get("feed_time");
                if (feedTimeStr != null && !feedTimeStr.isEmpty()) {
                    feedTimeStr = feedTimeStr.replace(" ", "T");
                    task.setFeedTime(LocalDateTime.parse(feedTimeStr));
                }
            }

            if (taskMap.containsKey("feed_weight")) {
                Object feedWeightObj = taskMap.get("feed_weight");
                if (feedWeightObj instanceof Number) {
                    task.setFeedWeight(BigDecimal.valueOf(((Number) feedWeightObj).doubleValue()));
                } else if (feedWeightObj != null) {
                    task.setFeedWeight(new BigDecimal(feedWeightObj.toString()));
                }
            }

            if (taskMap.containsKey("is_daily_feed")) {
                Object isDailyFeedObj = taskMap.get("is_daily_feed");
                if (isDailyFeedObj instanceof Number) {
                    task.setIsDailyFeed(((Number) isDailyFeedObj).intValue());
                } else if (isDailyFeedObj != null) {
                    task.setIsDailyFeed(Integer.parseInt(isDailyFeedObj.toString()));
                }
            }

            if (poolHistoryMapper.updateById(task) > 0) {
                Map<String, Object> result = new HashMap<>();
                result.put("code", 200);
                result.put("msg", "更新成功");
                return Result.success(result);
            } else {
                return Result.error("更新失败");
            }
        } catch (Exception e) {
            log.error("更新任务失败", e);
            return Result.error("更新失败: " + e.getMessage());
        }
    }

    @Override
    public Result<Object> batchDeleteTasks(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return Result.error("任务ID列表不能为空");
        }

        int successCount = 0;
        for (Integer id : ids) {
            if (poolHistoryMapper.deleteById(id) > 0) {
                successCount++;
            }
        }

        if (successCount > 0) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("msg", "成功删除 " + successCount + " 条任务");
            return Result.success(result);
        } else {
            return Result.error("删除失败");
        }
    }

    @Override
    public Result<Object> batchDispatchTasks(List<Map<String, Object>> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return Result.error("任务列表不能为空");
        }

        int successCount = 0;
        for (Map<String, Object> taskMap : tasks) {
            try {
                Integer id = (Integer) taskMap.get("id");
                if (id == null) {
                    continue;
                }

                LambdaUpdateWrapper<PoolHistory> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(PoolHistory::getId, id)
                        .set(PoolHistory::getIsPublish, 1);

                if (poolHistoryMapper.update(null, updateWrapper) > 0) {
                    successCount++;
                }
            } catch (Exception e) {
                log.error("下发任务失败", e);
            }
        }

        if (successCount > 0) {
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("message", "成功下发 " + successCount + " 条任务");
            return Result.success(result);
        } else {
            return Result.error("下发失败");
        }
    }

    @Override
    public Result<Object> stopDailyFeed(Map<String, Object> param) {
        try {
            String poolDetailedId = (String) param.get("pool_detailed_id");
            String feedTimeStr = (String) param.get("feed_time");

            if (poolDetailedId == null || feedTimeStr == null) {
                return Result.error("参数不完整");
            }

            feedTimeStr = feedTimeStr.replace(" ", "T");
            LocalDateTime feedTime = LocalDateTime.parse(feedTimeStr);

            LambdaUpdateWrapper<PoolHistory> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(PoolHistory::getPoolDetailedId, poolDetailedId)
                    .eq(PoolHistory::getFeedTime, feedTime)
                    .set(PoolHistory::getIsDailyFeed, 0);

            int count = poolHistoryMapper.update(null, updateWrapper);

            if (count > 0) {
                Map<String, Object> result = new HashMap<>();
                result.put("success", true);
                result.put("code", 200);
                result.put("msg", "停止每日投喂成功");
                return Result.success(result);
            } else {
                return Result.error("未找到对应任务");
            }
        } catch (Exception e) {
            log.error("停止每日投喂失败", e);
            return Result.error("停止失败: " + e.getMessage());
        }
    }

    // ========== 修复返回格式的方法 ==========

    @Override
    public Map<String, Object> getPoolHistoryPage(String poolDetailedId, Integer pageNum, Integer pageSize) {
        // 从 pool_log 表查询（这是鱼塘配置历史）
        LambdaQueryWrapper<PoolLog> qw = new LambdaQueryWrapper<>();

        if (poolDetailedId != null && !poolDetailedId.isBlank() && !"0".equals(poolDetailedId)) {
            if (poolDetailedId.contains("%")) {
                // 模糊查询：pool_1_% -> 查询一组的所有池塘
                String prefix = poolDetailedId.replace("%", "");
                qw.likeRight(PoolLog::getPoolDetailedId, prefix);
            } else {
                qw.eq(PoolLog::getPoolDetailedId, poolDetailedId);
            }
        }

        qw.orderByDesc(PoolLog::getCreatedAt);

        // 分页查询
        Page<PoolLog> page = new Page<>(pageNum != null ? pageNum : 1, pageSize != null ? pageSize : 15);
        IPage<PoolLog> pageResult = poolLogMapper.selectPage(page, qw);

        // 转换为前端需要的格式
        List<Map<String, Object>> records = pageResult.getRecords().stream().map(log -> {
            Map<String, Object> map = new HashMap<>();
            map.put("poolDetailedId", log.getPoolDetailedId());
            map.put("poolDetailedName", log.getPoolDetailedName());
            map.put("fishId", log.getFishId());
            map.put("fishName", log.getFishName());
            map.put("feedId", log.getFeedId());
            map.put("feedName", log.getFeedName());
            map.put("periodStart", log.getPeriodStart() != null ? log.getPeriodStart().format(DATE_TIME_FORMATTER) : null);
            map.put("periodEnd", log.getPeriodEnd() != null ? log.getPeriodEnd().format(DATE_TIME_FORMATTER) : null);
            map.put("poolStatus", log.getPoolStatus());
            return map;
        }).collect(Collectors.toList());

        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("total", pageResult.getTotal());
        return result;
    }
    @Override
    public List<Map<String, Object>> getFeedingHistoryList(String poolId, String startTime, String endTime) {
        LambdaQueryWrapper<PoolHistory> qw = new LambdaQueryWrapper<>();

        if (poolId != null && !poolId.isEmpty()) {
            qw.eq(PoolHistory::getPoolDetailedId, poolId);
        }

        if (startTime != null && !startTime.isEmpty()) {
            LocalDateTime start = LocalDateTime.parse(startTime.replace(" ", "T"));
            qw.ge(PoolHistory::getFeedTime, start);
        }
        if (endTime != null && !endTime.isEmpty()) {
            LocalDateTime end = LocalDateTime.parse(endTime.replace(" ", "T"));
            qw.le(PoolHistory::getFeedTime, end);
        }

        qw.orderByDesc(PoolHistory::getFeedTime);
        List<PoolHistory> list = poolHistoryMapper.selectList(qw);

        return list.stream().map(history -> {
            Map<String, Object> map = new HashMap<>();

            String poolName = history.getPoolDetailedId();
            PoolDetailed pool = poolDetailedMapper.selectById(history.getPoolDetailedId());
            if (pool != null && pool.getName() != null) {
                poolName = pool.getName();
            }
            map.put("poolName", poolName);

            map.put("feedingWeight", history.getFeedWeight() != null ? history.getFeedWeight() : BigDecimal.ZERO);

            if (history.getFeedTime() != null) {
                String timeStr = history.getFeedTime().format(DATE_TIME_FORMATTER);
                map.put("startTime", timeStr);
                map.put("endTime", timeStr);
                map.put("feedTimeHms", history.getFeedTime().format(TIME_FORMATTER));
            } else {
                map.put("startTime", "-");
                map.put("endTime", "-");
                map.put("feedTimeHms", "-");
            }

            map.put("processTime", "-");

            return map;
        }).collect(Collectors.toList());
    }
}