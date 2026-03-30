package com.xms.silver.modules.order.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("oms_order")
public class Order {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String orderNo;       // 对应 order_no
    private Long userId;          // 对应 user_id
    private BigDecimal totalAmount; // 对应 total_amount
    private Integer status;       // 对应 status
    private String receiverInfo;  // 对应 receiver_info (我们将姓名电话地址合并存进去)
    private String trackingNo;    // 对应 tracking_no
    private LocalDateTime paymentTime;
    private LocalDateTime deliveryTime;
    private LocalDateTime finishTime;
    private LocalDateTime createTime;
    @TableField(exist = false)
    private List<OrderItem> orderItemList;
}