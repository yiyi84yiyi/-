package com.shang.fish_plus.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shang.fish_plus.entity.TaskJob;

import java.util.List;

public interface TaskJobService {
    boolean saveTaskJob(TaskJob taskJob);

    boolean updateTaskJob(TaskJob taskJob);

    boolean deleteTaskJob(Long id);

    Page<TaskJob> getTaskJobPage(Integer current, Integer size);

    List<TaskJob> getTaskJobList();

    boolean triggerTaskJob(Long id);

    boolean startTaskJob(Long id);

    boolean stopTaskJob(Long id);
}
