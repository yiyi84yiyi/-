package com.shang.fish_plus.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shang.fish_plus.entity.SysJob;
import com.shang.fish_plus.mapper.SysJobMapper;
import com.shang.fish_plus.service.SysJobService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class SysJobServiceImpl implements SysJobService {
    private final SysJobMapper sysJobMapper;

    public SysJobServiceImpl(SysJobMapper sysJobMapper) {
        this.sysJobMapper = sysJobMapper;
    }

    @Override
    public IPage<SysJob> findPage(int current, int size, String jobDesc, String jobGroup) {
        Page<SysJob> page = new Page<>(current, size);
        return sysJobMapper.selectJobPage(page, jobDesc, jobGroup);
    }

    @Override
    public List<SysJob> list() {
        LambdaQueryWrapper<SysJob> qw = new LambdaQueryWrapper<>();
        qw.eq(SysJob::getIsDeleted, "0").orderByDesc(SysJob::getCreateDate);
        return sysJobMapper.selectList(qw);
    }

    @Override
    public SysJob get(String id) {
        return sysJobMapper.selectById(id);
    }

    @Override
    public SysJob save(SysJob job) {
        if (job.getId() == null || job.getId().isEmpty()) {
            job.setId(UUID.randomUUID().toString().replace("-", ""));
        }
        if (job.getIsDeleted() == null) job.setIsDeleted("0");
        if (job.getCreateDate() == null) job.setCreateDate(LocalDateTime.now());
        if (job.getUpdateDate() == null) job.setUpdateDate(LocalDateTime.now());
        if (job.getTriggerStatus() == null) job.setTriggerStatus(0);
        if (job.getTriggerLastTime() == null) job.setTriggerLastTime(0L);
        if (job.getTriggerNextTime() == null) job.setTriggerNextTime(0L);
        if (job.getCreateBy() == null || job.getCreateBy().isEmpty()) job.setCreateBy("system");
        if (job.getUpdateBy() == null || job.getUpdateBy().isEmpty()) job.setUpdateBy("system");
        sysJobMapper.insert(job);
        return job;
    }

    @Override
    public SysJob update(SysJob job) {
        job.setUpdateDate(LocalDateTime.now());
        sysJobMapper.updateById(job);
        return job;
    }

    @Override
    public boolean delete(SysJob job) {
        if (job == null || job.getId() == null || job.getId().isEmpty()) return false;
        SysJob exist = sysJobMapper.selectById(job.getId());
        if (exist == null) return false;
        exist.setIsDeleted("1");
        exist.setUpdateDate(LocalDateTime.now());
        return sysJobMapper.updateById(exist) > 0;
    }

    @Override
    public boolean start(SysJob job) {
        if (job == null || job.getId() == null) return false;
        SysJob exist = sysJobMapper.selectById(job.getId());
        if (exist == null) return false;
        exist.setTriggerStatus(1);
        exist.setTriggerLastTime(0L);
        exist.setTriggerNextTime(System.currentTimeMillis() + 60_000L);
        exist.setUpdateDate(LocalDateTime.now());
        return sysJobMapper.updateById(exist) > 0;
    }

    @Override
    public boolean stop(SysJob job) {
        if (job == null || job.getId() == null) return false;
        SysJob exist = sysJobMapper.selectById(job.getId());
        if (exist == null) return false;
        exist.setTriggerStatus(0);
        exist.setTriggerLastTime(0L);
        exist.setTriggerNextTime(0L);
        exist.setUpdateDate(LocalDateTime.now());
        return sysJobMapper.updateById(exist) > 0;
    }

    @Override
    public void trigger(SysJob job) {
        if (job == null || job.getId() == null) return;
        SysJob exist = sysJobMapper.selectById(job.getId());
        if (exist == null) return;
        exist.setTriggerLastTime(System.currentTimeMillis());
        exist.setUpdateDate(LocalDateTime.now());
        sysJobMapper.updateById(exist);
    }
}
