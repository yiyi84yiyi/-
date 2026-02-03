package com.shang.fish_plus.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.shang.fish_plus.entity.SysJob;
import org.springframework.context.annotation.Bean;

import java.util.List;

public interface SysJobService {
    IPage<SysJob> findPage(int current, int size, String jobDesc, String jobGroup);

    List<SysJob> list();

    SysJob get(String id);

    SysJob save(SysJob job);

    SysJob update(SysJob job);

    boolean delete(SysJob job);

    boolean start(SysJob job);

    boolean stop(SysJob job);

    void trigger(SysJob job);
}
