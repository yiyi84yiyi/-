package com.shang.fish_plus.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.shang.fish_plus.entity.SysJobLog;
import org.apache.ibatis.annotations.Param;

public interface SysJobLogMapper extends BaseMapper<SysJobLog> {
    IPage<SysJobLog> selectLogPage(IPage<SysJobLog> page, @Param("jobId") String jobId);
}
