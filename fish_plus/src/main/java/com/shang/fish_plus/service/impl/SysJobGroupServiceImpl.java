package com.shang.fish_plus.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shang.fish_plus.entity.SysJobGroup;
import com.shang.fish_plus.mapper.SysJobGroupMapper;
import com.shang.fish_plus.service.SysJobGroupService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SysJobGroupServiceImpl implements SysJobGroupService {
    private final SysJobGroupMapper sysJobGroupMapper;

    public SysJobGroupServiceImpl(SysJobGroupMapper sysJobGroupMapper) {
        this.sysJobGroupMapper = sysJobGroupMapper;
    }

    @Override
    public IPage<SysJobGroup> findPage(int current, int size, String title) {
        Page<SysJobGroup> page = new Page<>(current, size);
        LambdaQueryWrapper<SysJobGroup> qw = new LambdaQueryWrapper<>();
        qw.eq(SysJobGroup::getIsDeleted, "0");
        if (title != null && !title.isEmpty()) {
            qw.like(SysJobGroup::getTitle, title);
        }
        qw.orderByDesc(SysJobGroup::getCreateDate);
        return sysJobGroupMapper.selectPage(page, qw);
    }

    @Override
    public List<SysJobGroup> list() {
        LambdaQueryWrapper<SysJobGroup> qw = new LambdaQueryWrapper<>();
        qw.eq(SysJobGroup::getIsDeleted, "0").orderByDesc(SysJobGroup::getCreateDate);
        return sysJobGroupMapper.selectList(qw);
    }

    @Override
    public SysJobGroup get(String id) {
        return sysJobGroupMapper.selectById(id);
    }

    @Override
    public SysJobGroup save(SysJobGroup group) {
        if (group.getId() == null || group.getId().isEmpty()) {
            group.setId(String.valueOf(com.baomidou.mybatisplus.core.toolkit.IdWorker.getId()));
        }
        if (group.getIsDeleted() == null) group.setIsDeleted("0");
        if (group.getCreateDate() == null) group.setCreateDate(LocalDateTime.now());
        if (group.getUpdateDate() == null) group.setUpdateDate(LocalDateTime.now());
        if (group.getCreateBy() == null || group.getCreateBy().isEmpty()) group.setCreateBy("system");
        if (group.getUpdateBy() == null || group.getUpdateBy().isEmpty()) group.setUpdateBy("system");
        // 表 sys_job_group 中 app_name、title、address_type 为 NOT NULL，避免 500
        if (group.getAppName() == null || group.getAppName().isEmpty()) group.setAppName("");
        if (group.getTitle() == null || group.getTitle().isEmpty()) group.setTitle("");
        if (group.getAddressType() == null || group.getAddressType().isEmpty()) group.setAddressType("0");
        sysJobGroupMapper.insert(group);
        return group;
    }

    @Override
    public SysJobGroup update(SysJobGroup group) {
        group.setUpdateDate(LocalDateTime.now());
        if (group.getUpdateBy() == null || group.getUpdateBy().isEmpty()) group.setUpdateBy("system");
        sysJobGroupMapper.updateById(group);
        return group;
    }

    @Override
    public boolean delete(SysJobGroup group) {
        if (group == null || group.getId() == null || group.getId().isEmpty()) return false;
        SysJobGroup exist = sysJobGroupMapper.selectById(group.getId());
        if (exist == null) return false;
        exist.setIsDeleted("1");
        exist.setUpdateDate(LocalDateTime.now());
        exist.setUpdateBy(exist.getUpdateBy() != null ? exist.getUpdateBy() : "system");
        return sysJobGroupMapper.updateById(exist) > 0;
    }
}
