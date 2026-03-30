package com.xms.silver.modules.sys.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("sys_banner")
public class Banner {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String subTitle;
    private String imageUrl;
    private String linkUrl; // 点击要跳转的链接
    private Integer sort;   // 排序
    private Integer status; // 1:启用
    private LocalDateTime createTime;
}