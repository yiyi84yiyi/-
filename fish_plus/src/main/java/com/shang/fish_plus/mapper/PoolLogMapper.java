package com.shang.fish_plus.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shang.fish_plus.entity.PoolLog;
import org.apache.ibatis.annotations.Param;

public interface PoolLogMapper extends BaseMapper<PoolLog> {
    PoolLog selectLatestByPoolDetailedId(@Param("poolDetailedId") String poolDetailedId);
}
