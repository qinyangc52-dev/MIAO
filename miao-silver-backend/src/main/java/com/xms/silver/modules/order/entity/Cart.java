package com.xms.silver.modules.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("oms_cart_item") // ✅ 必须和数据库里的表名一模一样！
public class Cart {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long productId;
    private Integer quantity;
    private LocalDateTime createTime;

    // 辅助字段（不存数据库）
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private String productName;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private String productImage;
    @com.baomidou.mybatisplus.annotation.TableField(exist = false)
    private java.math.BigDecimal price;
}