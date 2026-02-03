package com.shang.fish_plus.controller;

import com.shang.fish_plus.common.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 用户控制器
 */
@RestController
@RequestMapping({"/api/system/user", "/system/user"})
public class UserController {

    /**
     * 更新个人信息
     * @param params 用户信息
     * @return 更新结果
     */
    @PostMapping("/updateInfo")
    public Result<Object> updateInfo(@RequestBody Map<String, Object> params) {
        // 模拟更新操作
        System.out.println("更新个人信息: " + params);
        return Result.success("更新成功");
    }

    /**
     * 修改密码
     * @param params 密码信息
     * @return 修改结果
     */
    @PostMapping("/updatePassword")
    public Result<Object> updatePassword(@RequestBody Map<String, Object> params) {
        // 模拟修改密码操作
        System.out.println("修改密码: " + params);
        return Result.success("修改密码成功");
    }

    /**
     * 保存用户
     * @param params 用户信息
     * @return 保存结果
     */
    @PostMapping("/save")
    public Result<Object> save(@RequestBody Map<String, Object> params) {
        // 模拟保存操作
        System.out.println("保存用户: " + params);
        return Result.success("保存成功");
    }

    /**
     * 更新用户
     * @param params 用户信息
     * @return 更新结果
     */
    @PostMapping("/update")
    public Result<Object> update(@RequestBody Map<String, Object> params) {
        // 模拟更新操作
        System.out.println("更新用户: " + params);
        return Result.success("更新成功");
    }

    /**
     * 删除用户
     * @param params 用户ID
     * @return 删除结果
     */
    @PostMapping("/delete")
    public Result<Object> delete(@RequestBody Map<String, Object> params) {
        // 模拟删除操作
        System.out.println("删除用户: " + params);
        return Result.success("删除成功");
    }

    /**
     * 获取用户列表
     * @return 用户列表
     */
    @PostMapping("/list")
    public Result<Object> list() {
        // 模拟获取用户列表
        return Result.success("获取用户列表成功");
    }

    /**
     * 获取用户详情
     * @param params 用户ID
     * @return 用户详情
     */
    @PostMapping("/get")
    public Result<Object> get(@RequestBody Map<String, Object> params) {
        // 模拟获取用户详情
        System.out.println("获取用户详情: " + params);
        return Result.success("获取用户详情成功");
    }

    /**
     * 更新用户状态
     * @param params 用户状态信息
     * @return 更新结果
     */
    @PostMapping("/updateUserStatus")
    public Result<Object> updateUserStatus(@RequestBody Map<String, Object> params) {
        // 模拟更新用户状态
        System.out.println("更新用户状态: " + params);
        return Result.success("更新用户状态成功");
    }
}
