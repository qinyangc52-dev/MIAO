package com.xms.silver.modules.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xms.silver.modules.order.entity.Order;

import java.util.List;

public interface OrderService extends IService<Order> {
    /**
     * 创建订单
     * @param userId 用户ID
     * @param receiverName 收货人姓名
     * @param address 收货地址
     * @param phone 联系电话
     * @return 生成的订单号
     */
    String createOrder(Long userId, String receiverName, String address, String phone);

    // 【新增】获取用户所有订单（包含详情）
    List<Order> getUserOrders(Long userId);

    // ... 原有代码 ...

    // 【新增】管理员：获取所有订单
    List<Order> getAllOrders();

    // 【新增】管理员：发货 (修改状态)
    void shipOrder(Long orderId);
}