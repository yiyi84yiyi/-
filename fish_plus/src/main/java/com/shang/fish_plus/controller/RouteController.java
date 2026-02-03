package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.service.RouteService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping({"/api/route", "/route"})
public class RouteController {

    @Resource
    private RouteService routeService;

    @GetMapping("/getUserRoutes")
    public Result<Object> getUserRoutes() {
        log.info("获取用户路由");
        Map<String, Object> data = routeService.getUserRoutes();
        return Result.success(data);
    }
}