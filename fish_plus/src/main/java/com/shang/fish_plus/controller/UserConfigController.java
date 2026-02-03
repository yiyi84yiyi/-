package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping({"/api/system/userConfig", "/system/userConfig"})
public class UserConfigController {

    @GetMapping("/get")
    public Result<Object> getUserConfig() {
        log.info("获取用户个性化配置");
        Map<String, Object> data = new HashMap<>();
        // 默认配置 JSON 字符串，必须包含 language 且为 zh_CN（与前端 i18n messages 的 key 一致）
        String defaultConfigValue = "{\"language\":\"zh_CN\",\"layout\":\"side\",\"sideMenuWidth\":200,\"sideMenuTheme\":\"dark\",\"colorIndex\":0,\"pageWidth\":\"99%\",\"borderRadius\":6,\"pageTagFlag\":true,\"pageTagStyle\":\"button\",\"breadCrumbFlag\":true,\"footerFlag\":true,\"helpDocFlag\":false,\"helpDocExpandFlag\":false,\"watermarkFlag\":false,\"websiteName\":\"智能投喂\",\"primaryColor\":\"#1677ff\",\"compactFlag\":false,\"tableTextAlign\":\"center\",\"animateMode\":\"fade\"}";
        data.put("configValue", defaultConfigValue);
        data.put("quickEntryValue", null);
        return Result.success(data);
    }

    @PostMapping("/save")
    public Result<Void> save(@RequestBody java.util.Map<String, Object> param) {
        log.info("保存用户配置: {}", param);
        return Result.success();
    }

    @PostMapping("/saveQuickEntry")
    public Result<Void> saveQuickEntry(@RequestBody java.util.Map<String, Object> param) {
        log.info("保存快捷入口: {}", param);
        return Result.success();
    }
}