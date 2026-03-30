package com.xms.silver.modules.sys.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xms.silver.modules.sys.entity.User;
import com.xms.silver.modules.sys.mapper.UserMapper;
import com.xms.silver.modules.sys.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}