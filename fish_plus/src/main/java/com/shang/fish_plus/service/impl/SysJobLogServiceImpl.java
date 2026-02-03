package com.shang.fish_plus.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shang.fish_plus.entity.SysJobLog;
import com.shang.fish_plus.mapper.SysJobLogMapper;
import com.shang.fish_plus.service.SysJobLogService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysJobLogServiceImpl implements SysJobLogService {

    private final SysJobLogMapper sysJobLogMapper;

    public SysJobLogServiceImpl(SysJobLogMapper sysJobLogMapper) {
        this.sysJobLogMapper = sysJobLogMapper;
    }

    @Override
    public IPage<SysJobLog> findPage(int current, int size, String jobId) {
        Page<SysJobLog> page = new Page<>(current, size);
        LambdaQueryWrapper<SysJobLog> qw = new LambdaQueryWrapper<>();
        if (jobId != null && !jobId.isEmpty()) {
            qw.eq(SysJobLog::getJobId, jobId);
        }
        qw.orderByDesc(SysJobLog::getTriggerTime);
        return sysJobLogMapper.selectPage(page, qw);
    }

    @Override
    public List<SysJobLog> list(String jobId) {
        LambdaQueryWrapper<SysJobLog> qw = new LambdaQueryWrapper<>();
        if (jobId != null && !jobId.isEmpty()) {
            qw.eq(SysJobLog::getJobId, jobId);
        }
        qw.orderByDesc(SysJobLog::getTriggerTime);
        return sysJobLogMapper.selectList(qw);
    }

    @Override
    public SysJobLog get(String id) {
        return sysJobLogMapper.selectById(id);
    }

    @Override
    public SysJobLog save(SysJobLog log) {
        if (log.getId() == null || log.getId().isEmpty()) {
            log.setId(String.valueOf(com.baomidou.mybatisplus.core.toolkit.IdWorker.getId()));
        }
        sysJobLogMapper.insert(log);
        return log;
    }

    @Override
    public SysJobLog update(SysJobLog log) {
        sysJobLogMapper.updateById(log);
        return log;
    }

    @Override
    public boolean delete(SysJobLog log) {
        if (log == null || log.getId() == null || log.getId().isEmpty()) return false;
        return sysJobLogMapper.deleteById(log.getId()) > 0;
    }
}