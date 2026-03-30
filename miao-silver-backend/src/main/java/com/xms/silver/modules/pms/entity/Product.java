package com.xms.silver.modules.pms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("pms_product")
public class Product {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long categoryId; // 分类ID
    private String name;     // 商品名称
    private String subTitle; // 副标题 (卖点)

    private String mainImage; // 主图
    private String subImages; // 更多图片 (JSON格式或逗号分隔)

    private BigDecimal price; // 价格
    private Integer stock;    // 库存

    private Double weight;   // 重量 (克)
    private String material; // 材质 (如：999足银)

    // 对应数据库的 detail 字段
    private String detail;

    private Integer status; // 1:上架 0:下架
    private Integer isHot;  // 1:热门 0:普通

    private LocalDateTime createTime;
}