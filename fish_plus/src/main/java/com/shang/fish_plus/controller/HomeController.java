package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping({"/api", ""})
public class HomeController {
    @GetMapping("/home/amount/statistics")
    public Result<Map<String, Object>> amountStatistics() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalAmount", 0);
        data.put("orderCount", 0);
        data.put("receiveAmount", 0);
        return Result.success(data);
    }

    @GetMapping("/home/wait/handle")
    public Result<Object> waitHandle() {
        return Result.success(Collections.emptyList());
    }
}
