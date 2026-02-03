package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping({"/api", ""})
public class LoginController {
    @GetMapping("/login/logout")
    public Result<Object> logout() {
        log.info("用户登出");
        return Result.success();
    }
}
