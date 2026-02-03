package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping({"/api/system/config", "/system/config"})
public class SystemConfigController {
    @GetMapping("/getConfigByKeys")
    public Result<Object> getConfigKeys(@RequestParam String keys){
        log.info("获取配置 keys= {}",keys);
        Map<String , Object> data = new HashMap<>();
        if(keys.contains("has_dept_post")){
            data.put("has_dept_post","1");
        }
        return Result.success( data);
    }

}
