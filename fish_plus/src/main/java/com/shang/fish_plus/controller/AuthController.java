package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import com.shang.fish_plus.dto.CaptchaResponse;
import com.shang.fish_plus.dto.LoginIdentity;
import com.shang.fish_plus.dto.LoginUserInfo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@RestController
/**
 * 说明：
 * - 前端 axios baseURL 常配置为 '/api'（见 smart-farming/.env.development）
 * - 但历史代码里也可能直接请求 '/oauth/token'（不带 /api）
 * 为了避免因路径差异导致 No static resource，这里同时兼容两套路径：
 * - /api/oauth/token
 * - /oauth/token
 */
@RequestMapping({"/api", ""})
public class AuthController {

    /** 与 fish 一致：当前登录用户 ID（system / zntw / lida），用于 getUserInfo、getUserRoutes、getIdentityList */
    private static volatile String currentUserId = "lida";

    /**
     * 简易验证码缓存（联调用）：
     * - key: uuid
     * - value: code + expireAtMillis
     *
     * 不引入第三方依赖，直接返回 SVG base64 给前端 <img :src="..."> 显示。
     */
    private static final Map<String, CaptchaEntry> CAPTCHA_STORE = new ConcurrentHashMap<>();
    private static final long CAPTCHA_EXPIRE_SECONDS = 60L;
    private static final String DEFAULT_PASSWORD = "123456";

    /** 供 RouteServiceImpl 等获取当前登录用户，以便按用户返回菜单 */
    public static String getCurrentUserId() {
        return currentUserId != null ? currentUserId : "lida";
    }

    private static final String SYSTEM_ID = "system";

    /** 构造 system 的虚拟身份：超级管理员（与 fish OauthController.getUserInfo 一致） */
    private static LoginIdentity buildSystemIdentity() {
        LoginIdentity identity = new LoginIdentity();
        identity.setIdentityId(SYSTEM_ID);
        identity.setIdentityName("超级管理员");
        return identity;
    }

    /** 构造普通用户默认身份 */
    private static LoginIdentity buildDefaultIdentity() {
        LoginIdentity identity = new LoginIdentity();
        identity.setIdentityId("1");
        identity.setIdentityName("默认身份");
        return identity;
    }

    /** 按账户返回展示用昵称 */
    private static String nicknameFor(String uid) {
        if (SYSTEM_ID.equals(uid)) return "超级管理员";
        if ("lida".equals(uid)) return "lida";
        if ("zntw".equals(uid)) return "zntw";
        return "默认身份";
    }

    @GetMapping("/oauth/getIdentityList")
    public Result<List<LoginIdentity>> getIdentityList() {
        if (SYSTEM_ID.equals(currentUserId)) {
            return Result.success(Collections.singletonList(buildSystemIdentity()));
        }
        return Result.success(Collections.singletonList(buildDefaultIdentity()));
    }

    @GetMapping("/oauth/captcha")
    public Result<CaptchaResponse> getCaptcha() {
        // 生成 4 位数字验证码
        String code = String.format("%04d", ThreadLocalRandom.current().nextInt(0, 10000));
        String uuid = java.util.UUID.randomUUID().toString();
        long expireAt = System.currentTimeMillis() + CAPTCHA_EXPIRE_SECONDS * 1000;
        CAPTCHA_STORE.put(uuid, new CaptchaEntry(code, expireAt));

        // 生成可直接用于 <img src="..."> 的 data-uri（SVG）
        String svg = buildCaptchaSvg(code);
        String base64 = Base64.getEncoder().encodeToString(svg.getBytes(StandardCharsets.UTF_8));

        CaptchaResponse resp = new CaptchaResponse();
        resp.setImage("data:image/svg+xml;base64," + base64);
        resp.setUuid(uuid);
        resp.setExpire(CAPTCHA_EXPIRE_SECONDS);
        return Result.success(resp);
    }

    @PostMapping("/oauth/token")
    public Result<LoginUserInfo> login(@RequestBody(required = false) java.util.Map<String, Object> body) {
        // 1) 基本字段读取（与前端 loginForm 对齐）
        String account = null;
        String password = null;
        String captchaUuid = null;
        String captchaCode = null;
        if (body != null) {
            if (body.containsKey("username")) {
                account = (String) body.get("username");
            } else if (body.containsKey("account")) {
                account = (String) body.get("account");
            }

            Object pwdObj = body.get("password");
            if (pwdObj != null) password = String.valueOf(pwdObj);

            Object uuidObj = body.get("captchaUuid");
            if (uuidObj != null) captchaUuid = String.valueOf(uuidObj);

            Object codeObj = body.get("captchaCode");
            if (codeObj != null) captchaCode = String.valueOf(codeObj);
        }

        // 2) 校验验证码（前端必填 captchaCode/captchaUuid）
        if (captchaUuid == null || captchaUuid.isBlank() || captchaCode == null || captchaCode.isBlank()) {
            return Result.error(400, "验证码不能为空");
        }
        CaptchaEntry entry = CAPTCHA_STORE.get(captchaUuid);
        if (entry == null || entry.isExpired()) {
            CAPTCHA_STORE.remove(captchaUuid);
            return Result.error(400, "验证码已过期，请点击验证码刷新");
        }
        if (!entry.code().equalsIgnoreCase(captchaCode.trim())) {
            return Result.error(400, "验证码错误");
        }
        // 一次性验证码：用完即删
        CAPTCHA_STORE.remove(captchaUuid);

        // 3) 校验密码：统一为 123456
        if (password == null || password.isBlank()) {
            return Result.error(400, "密码不能为空");
        }
        if (!DEFAULT_PASSWORD.equals(password)) {
            return Result.error(400, "密码错误（默认密码为 123456）");
        }

        // 4) 校验账号（允许联调用的固定账号）
        if (account == null || account.isBlank()) {
            return Result.error(400, "用户名不能为空");
        }
        if (!("system".equals(account) || "lida".equals(account) || "zntw".equals(account))) {
            return Result.error(400, "账号不存在（可用：system / lida / zntw）");
        }

        if ("system".equals(account)) {
            currentUserId = "system";
        } else if ("lida".equals(account)) {
            currentUserId = "lida";
        } else if ("zntw".equals(account)) {
            currentUserId = "zntw";
        } else {
            currentUserId = "lida";  // 未传或其它账号时默认 lida
        }

        LoginIdentity identity = SYSTEM_ID.equals(currentUserId) ? buildSystemIdentity() : buildDefaultIdentity();
        LoginUserInfo info = new LoginUserInfo();
        info.setUserId(currentUserId);
        info.setIdentityList(Collections.singletonList(identity));
        info.setIdentityId(identity.getIdentityId());
        info.setAccessToken("fake-token-" + System.currentTimeMillis());
        info.setRefreshToken("fake-refresh-" + System.currentTimeMillis());
        info.setId(1);
        info.setUsername(currentUserId);
        info.setNickname(nicknameFor(currentUserId));
        info.setPhone("13800000000");
        info.setRemarks("");
        info.setAvatar("");
        return Result.success(info);
    }

    @GetMapping("/oauth/getUserInfo")
    public Result<LoginUserInfo> getUserInfo() {
        LoginIdentity identity = SYSTEM_ID.equals(currentUserId) ? buildSystemIdentity() : buildDefaultIdentity();
        LoginUserInfo user = new LoginUserInfo();
        user.setUserId(currentUserId);
        user.setIdentityList(Collections.singletonList(identity));
        user.setIdentityId(identity.getIdentityId());
        user.setAccessToken("fake-token-" + System.currentTimeMillis());
        user.setRefreshToken("fake-refresh-" + System.currentTimeMillis());
        user.setId(1);
        user.setUsername(currentUserId);
        user.setNickname(nicknameFor(currentUserId));
        user.setPhone("13800000000");
        user.setRemarks("示例用户");
        user.setAvatar("");
        return Result.success(user);
    }

    /**
     * 生成一个最简 SVG 验证码（无需引入图片库）。
     * 前端直接使用 data:image/svg+xml;base64,... 作为 <img src>。
     */
    private static String buildCaptchaSvg(String code) {
        // 为了避免某些浏览器对 svg+xml 中中文/特殊字符兼容问题，这里仅使用 ASCII
        return """
                <svg xmlns="http://www.w3.org/2000/svg" width="120" height="40" viewBox="0 0 120 40">
                  <rect width="120" height="40" rx="6" ry="6" fill="#f3f4f6"/>
                  <line x1="10" y1="30" x2="110" y2="10" stroke="#c7d2fe" stroke-width="2"/>
                  <line x1="10" y1="10" x2="110" y2="30" stroke="#ddd6fe" stroke-width="2"/>
                  <text x="60" y="27" text-anchor="middle"
                        font-family="Arial, Helvetica, sans-serif"
                        font-size="20" font-weight="700"
                        fill="#111827" letter-spacing="4">"""
                + code +
                """
                  </text>
                </svg>
                """;
    }

    private record CaptchaEntry(String code, long expireAtMillis) {
        boolean isExpired() {
            return System.currentTimeMillis() > expireAtMillis;
        }
    }
}