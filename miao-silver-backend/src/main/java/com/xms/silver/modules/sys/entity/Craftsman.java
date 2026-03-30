package com.xms.silver.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("sys_craftsman")
public class Craftsman {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String title;
    private String avatar;
    private String skill;
    private String description;
    private Integer sort;
    private LocalDateTime createTime;
}