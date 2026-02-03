package com.shang.fish_plus.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.shang.fish_plus.entity.SysJobLog;

import java.util.List;

public interface SysJobLogService {

    IPage<SysJobLog> findPage(int current, int size, String jobId);

    List<SysJobLog> list(String jobId);

    SysJobLog get(String id);

    SysJobLog save(SysJobLog log);

    SysJobLog update(SysJobLog log);

    boolean delete(SysJobLog log);
}
