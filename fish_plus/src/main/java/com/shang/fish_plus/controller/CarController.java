package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.service.CarService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping({"/api", ""})
public class CarController {
    private final CarService carService;
    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/carStatus/getCurrentCarStatus")
    public Result<Object> getCurrentCarStatus(){
        log.info("获取当前小车状态请求");
        return Result.success(carService.getCurrentCarStatus());
    }

    @GetMapping("/axle/latest")
    public Result<Object> getLatestAxlePosition(){
        log.info("获取当前小车位置请求");
        return Result.success(carService.getLatestAxlePosition());
    }
}
