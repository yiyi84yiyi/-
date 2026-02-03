package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping({"/api/message/messageUser", "/message/messageUser"})
public class MessageUserController {

    @GetMapping("/messageCount")
    public Result<Integer> messageCount() {
        log.info("获取未读消息数量");
        return Result.success(0);   // 先返回0条未读
    }
}