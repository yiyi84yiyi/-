package com.shang.fish_plus.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shang.fish_plus.entity.SysJob;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

@Mapper
public interface SysJobMapper extends BaseMapper<SysJob> {
    IPage<SysJob> selectJobPage(
            Page<SysJob> page,
            @Param("jobDesc") String jobDesc,
            @Param("jobGroup") String jobGroup
    );
}
