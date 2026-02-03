package com.shang.fish_plus.dto;

import lombok.Data;

@Data
public class CaptchaResponse {
    /** 验证码图片（建议为 data-uri：data:image/svg+xml;base64,...，可直接用于 <img src>） */
    private String image;
    /** 验证码 uuid（前端登录时需回传 captchaUuid） */
    private String uuid;
    private Long expire;    // 过期秒数
}
