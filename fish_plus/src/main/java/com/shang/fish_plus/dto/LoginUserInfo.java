package com.shang.fish_plus.dto;

import lombok.Data;

import java.util.List;

@Data
public class LoginUserInfo {
    /**
     * 可选身份列表（前端会看 length）
     */
    private List<LoginIdentity> identityList;

    /**
     * 当前选择的身份ID
     */
    private String identityId;

    /**
     * 访问 token
     */
    private String accessToken;

    /**
     * 刷新 token（先随便返回一个字符串）
     */
    private String refreshToken;

    // ==================== 用户基础信息 ====================

    private Integer id;
    private String username;
    private String nickname;
    private String phone;
    private String remarks;
    private String avatar;

    private String userId;
}
