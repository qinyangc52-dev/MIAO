package com.xms.silver.modules.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xms.silver.modules.order.entity.Cart;
import com.xms.silver.modules.order.mapper.CartMapper;
import com.xms.silver.modules.order.service.CartService;
import com.xms.silver.modules.product.entity.Product;
import com.xms.silver.modules.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl extends ServiceImpl<CartMapper, Cart> implements CartService {

    @Autowired
    private ProductService productService;

    @Override
    public List<Cart> getUserCart(Long userId) {
        // 1. 查出该用户购物车里所有的记录
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, userId);
        wrapper.orderByDesc(Cart::getCreateTime);
        List<Cart> cartList = this.list(wrapper);

        // 2. 遍历购物车，把商品详情填进去 (简单的循环查询，毕设够用了)
        for (Cart cart : cartList) {
            Product product = productService.getById(cart.getProductId());
            if (product != null) {
                cart.setProductName(product.getName());
                cart.setProductImage(product.getMainImage());
                cart.setPrice(product.getPrice());
            }
        }
        return cartList;
    }
}