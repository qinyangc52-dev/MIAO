package com.xms.silver.modules.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("pms_product") // 对应数据库表名
public class Product {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long categoryId;
    private String name;
    private String subTitle;
    private String mainImage; // 商品主图URL
    private BigDecimal price; // 价格用 BigDecimal 计算更精确
    private Integer stock;
    private Integer status;   // 1-上架 0-下架
    private LocalDateTime createTime;
}