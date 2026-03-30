package com.xms.silver.modules.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper; // 1. 新增：引入 JSON 工具
import com.xms.silver.modules.order.entity.Cart;
import com.xms.silver.modules.order.entity.Order;
import com.xms.silver.modules.order.entity.OrderItem;
import com.xms.silver.modules.order.mapper.OrderItemMapper;
import com.xms.silver.modules.order.mapper.OrderMapper;
import com.xms.silver.modules.order.service.CartService;
import com.xms.silver.modules.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private CartService cartService;
    @Autowired
    private OrderItemMapper orderItemMapper;

    // 2. 新增：注入 ObjectMapper 用于转换 JSON
    @Autowired
    private ObjectMapper objectMapper;

    @Override
    @Transactional
    public String createOrder(Long userId, String receiverName, String address, String phone) {
        // 1. 获取购物车
        List<Cart> cartList = cartService.getUserCart(userId);
        if (cartList == null || cartList.isEmpty()) {
            throw new RuntimeException("购物车为空");
        }

        // 2. 准备数据
        String orderNo = UUID.randomUUID().toString().replace("-", "");
        BigDecimal orderTotalAmount = BigDecimal.ZERO;

        // 3. 创建订单主表对象
        Order order = new Order();
        order.setUserId(userId);
        order.setOrderNo(orderNo);
        order.setStatus(0); // 待付款
        order.setCreateTime(LocalDateTime.now());

        // 【关键修改】将收货信息转为 JSON 格式
        try {
            Map<String, String> infoMap = new HashMap<>();
            infoMap.put("name", receiverName);
            infoMap.put("phone", phone);
            infoMap.put("address", address);
            // 结果会变成类似：{"name":"张三","phone":"138...","address":"..."}
            String jsonInfo = objectMapper.writeValueAsString(infoMap);
            order.setReceiverInfo(jsonInfo);
        } catch (Exception e) {
            // 如果转换失败，兜底写一个简单的 JSON，防止报错
            order.setReceiverInfo("{}");
            e.printStackTrace();
        }

        // 计算总金额
        for (Cart item : cartList) {
            BigDecimal itemTotal = item.getPrice().multiply(new BigDecimal(item.getQuantity()));
            orderTotalAmount = orderTotalAmount.add(itemTotal);
        }
        order.setTotalAmount(orderTotalAmount);

        this.save(order);

        // 4. 保存订单详情
        for (Cart cartItem : cartList) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setOrderNo(orderNo);
            orderItem.setProductId(cartItem.getProductId());
            orderItem.setProductName(cartItem.getProductName());
            orderItem.setProductImage(cartItem.getProductImage());
            orderItem.setCurrentPrice(cartItem.getPrice());
            orderItem.setQuantity(cartItem.getQuantity());

            BigDecimal itemTotal = cartItem.getPrice().multiply(new BigDecimal(cartItem.getQuantity()));
            orderItem.setTotalPrice(itemTotal);

            orderItemMapper.insert(orderItem);
        }

        // 5. 清空购物车
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        cartService.remove(wrapper);
        return orderNo;


    }
    @Override
    public List<Order> getUserOrders(Long userId) {
        // 1. 查出该用户的所有订单（按时间倒序）
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getUserId, userId);
        wrapper.orderByDesc(Order::getCreateTime);
        List<Order> orderList = this.list(wrapper);

        // 2. 遍历每个订单，把里面的商品查出来填进去
        for (Order order : orderList) {
            LambdaQueryWrapper<OrderItem> itemWrapper = new LambdaQueryWrapper<>();
            itemWrapper.eq(OrderItem::getOrderId, order.getId());
            List<OrderItem> itemList = orderItemMapper.selectList(itemWrapper);

            // 将查询到的商品列表塞入 order 对象 (Order 实体类里记得加那个 List<OrderItem> 字段)
            order.setOrderItemList(itemList);
        }

        return orderList;
    }
    // ... 原有代码 ...

    @Override
    public List<Order> getAllOrders() {
        // 管理员看所有订单，按时间倒序
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Order::getCreateTime);
        List<Order> list = this.list(wrapper);

        // 同样需要填充商品详情（为了后台能看到买了啥）
        for (Order order : list) {
            LambdaQueryWrapper<OrderItem> itemWrapper = new LambdaQueryWrapper<>();
            itemWrapper.eq(OrderItem::getOrderId, order.getId());
            order.setOrderItemList(orderItemMapper.selectList(itemWrapper));
        }
        return list;
    }

    @Override
    public void shipOrder(Long orderId) {
        Order order = this.getById(orderId);
        if (order != null) {
            order.setStatus(1); // 1 代表已发货 (根据之前的字典: 0待付款 1待发货... 这里简化逻辑，直接设为 2已发货)
            // 修正：根据 OrderList.vue 里的字典，1是待发货，2是已发货。
            // 我们假设用户下单后默认是 0(待付款/已下单)，管理员发货后变成 2(已发货)
            order.setStatus(2);
            this.updateById(order);
        }
    }
}