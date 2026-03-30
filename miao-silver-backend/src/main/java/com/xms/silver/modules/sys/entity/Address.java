package com.xms.silver.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_address")
public class Address {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;   // 属于哪个用户
    private String name;   // 收货人姓名
    private String phone;  // 收货人电话
    private String address; // 详细地址 (例如：贵州省凯里市...)
}