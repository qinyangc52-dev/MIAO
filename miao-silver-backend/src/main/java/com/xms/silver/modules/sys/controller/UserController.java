package com.xms.silver.modules.sys.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xms.silver.common.Result;
import com.xms.silver.modules.sys.entity.User;
import com.xms.silver.modules.sys.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/user") // 这里的路径是 /user
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    // ==========================================
    // 1. 登录接口 (你之前可能缺了这个方法！)
    // ==========================================
    @PostMapping("/login")
    public Result<User> login(@RequestBody User loginUser) {
        // 1. 根据用户名查询
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, loginUser.getUsername());
        User user = userService.getOne(wrapper);

        // 2. 校验用户是否存在
        if (user == null) {
            return Result.error("用户名不存在");
        }

        // 3. 校验密码 (实际项目中建议加密，这里先明文比对)
        if (!user.getPassword().equals(loginUser.getPassword())) {
            return Result.error("密码错误");
        }

        // 4. 登录成功
        return Result.success(user);
    }

    // ==========================================
    // 2. 注册接口
    // ==========================================
    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, user.getUsername());
        User existUser = userService.getOne(wrapper);

        if (existUser != null) {
            return Result.error("用户名已存在");
        }

        if (user.getNickname() == null) {
            user.setNickname("银饰藏家" + System.currentTimeMillis() % 1000);
        }

        user.setRole("USER"); // 默认角色
        user.setCreateTime(LocalDateTime.now());

        userService.save(user);
        return Result.success("注册成功");
    }
    // ... 原有的代码 ...

    // 【新增】修改个人信息接口
    @PutMapping("/update")
    public Result<User> update(@RequestBody User user) {
        // user 对象里应该包含 id 和要修改的信息
        userService.updateById(user);

        // 修改完后，查出最新的数据返回给前端，更新页面缓存
        User newUser = userService.getById(user.getId());
        return Result.success(newUser);
    }

}