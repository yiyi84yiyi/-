package com.shang.fish_plus.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.shang.fish_plus.entity.SysJobGroup;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SysJobGroupService {
    IPage<SysJobGroup> findPage(int current, int size, String title);

    List<SysJobGroup> list();

    SysJobGroup get(String id);

    SysJobGroup save(SysJobGroup group);

    SysJobGroup update(SysJobGroup group);

    boolean delete(SysJobGroup group);

}
