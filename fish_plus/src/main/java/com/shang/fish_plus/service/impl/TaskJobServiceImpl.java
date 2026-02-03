package com.shang.fish_plus.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shang.fish_plus.entity.TaskJob;
import com.shang.fish_plus.mapper.TaskJobMapper;
import com.shang.fish_plus.service.CarService;
import com.shang.fish_plus.service.TaskJobService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskJobServiceImpl implements TaskJobService {
    private final CarService carService;
    private final TaskJobMapper taskJobMapper;

    public TaskJobServiceImpl(CarService carService, TaskJobMapper taskJobMapper) {
        this.carService = carService;
        this.taskJobMapper = taskJobMapper;
    }

    @Override
    public boolean saveTaskJob(TaskJob taskJob){
        if (taskJob == null){
            return false;
        }
        if(taskJob.getCreateTime()==null){
            taskJob.setCreateTime(LocalDateTime.now());
        }
        if(taskJob.getUpdateTime()==null){
            taskJob.setUpdateTime(LocalDateTime.now());
        }
        if(taskJob.getStatus()==null){
            taskJob.setStatus(0);
        }
        return taskJobMapper.insert(taskJob)>0;
    }

    @Override
    public boolean updateTaskJob(TaskJob taskJob){
        if (taskJob == null || taskJob.getId() == null){
            return false;
        }
        taskJob.setUpdateTime(LocalDateTime.now());
        return taskJobMapper.updateById(taskJob) > 0;
    }

    @Override
    public boolean deleteTaskJob(Long id){
        if (id==null){
            return false;
        }
        return taskJobMapper.deleteById(id) > 0;
    }

    @Override
    public Page<TaskJob> getTaskJobPage(Integer current, Integer size){
        Page<TaskJob> page = new Page<>(current != null ? current : 1, size != null ? size : 10);
        LambdaQueryWrapper<TaskJob> qw = new LambdaQueryWrapper<>();
        qw.orderByDesc(TaskJob::getUpdateTime);
        return taskJobMapper.selectPage(page, qw);
    }

    @Override
    public List<TaskJob> getTaskJobList(){
        LambdaQueryWrapper<TaskJob> qw = new LambdaQueryWrapper<>();
        qw.orderByDesc(TaskJob::getCreateTime);
        return taskJobMapper.selectList(qw);
    }

    @Override
    public boolean triggerTaskJob(Long id){
       TaskJob taskJob = taskJobMapper.selectById(id);
       if(taskJob == null){
           return false;
       }
       taskJob.setStatus(1);
       taskJob.setUpdateTime(LocalDateTime.now());
       return taskJobMapper.updateById(taskJob) > 0;
    }

    @Override
    public boolean startTaskJob(Long id){
        TaskJob taskJob = taskJobMapper.selectById(id);
        if(taskJob == null){
            return false;
        }
        taskJob.setStatus(1);
        taskJob.setUpdateTime(LocalDateTime.now());
        return taskJobMapper.updateById(taskJob) > 0;
    }

    @Override
    public boolean stopTaskJob(Long id){
        TaskJob taskJob = taskJobMapper.selectById(id);
        if(taskJob == null){
            return false;
        }
        taskJob.setStatus(3);
        taskJob.setUpdateTime(LocalDateTime.now());
        return taskJobMapper.updateById(taskJob) > 0;
    }
}
