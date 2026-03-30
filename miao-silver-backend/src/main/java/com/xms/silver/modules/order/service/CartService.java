package com.xms.silver.modules.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xms.silver.modules.order.entity.Cart;
import java.util.List;

public interface CartService extends IService<Cart> {
    // 定义一个专门的方法：获取某用户的购物车列表（包含商品详情）
    List<Cart> getUserCart(Long userId);
}