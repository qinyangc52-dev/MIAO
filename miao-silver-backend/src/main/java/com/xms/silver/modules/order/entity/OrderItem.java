package com.xms.silver.modules.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;

@Data
@TableName("oms_order_item")
public class OrderItem {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long orderId;       // 对应 order_id
    private String orderNo;     // 对应 order_no
    private Long productId;     // 对应 product_id
    private String productName; // 对应 product_name
    private String productImage;// 对应 product_image (注意这里改了)
    private BigDecimal currentPrice; // 对应 current_price (购买时的单价)
    private Integer quantity;   // 对应 quantity
    private BigDecimal totalPrice;   // 对应 total_price (单价*数量)
}