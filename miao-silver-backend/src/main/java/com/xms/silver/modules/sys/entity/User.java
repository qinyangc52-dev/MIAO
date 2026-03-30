package com.xms.silver.modules.sys.entity; // 注意包名变成了 sys

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("sys_user") // 对应你的数据库表名
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String username;
    private String password;
    private String nickname;

    // 补全你数据库里的其他字段
    private String phone;
    private String email;
    private String avatar;

    // 【关键】数据库里是 varchar，这里用 String
    private String role;

    private LocalDateTime createTime;
}