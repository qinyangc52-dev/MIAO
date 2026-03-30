package com.xms.silver.modules.order.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xms.silver.common.Result;
import com.xms.silver.modules.order.entity.Cart;
import com.xms.silver.modules.order.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/oms/cart") // ✅ 统一路由：/oms/cart
@CrossOrigin
public class CartController {

    @Autowired
    private CartService cartService;

    // 1. 加入购物车
    @PostMapping("/add")
    public Result<String> add(@RequestBody Cart cart) {
        // 查重：同一个用户、同一个商品
        LambdaQueryWrapper<Cart> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Cart::getUserId, cart.getUserId())
                .eq(Cart::getProductId, cart.getProductId());

        Cart exist = cartService.getOne(wrapper);
        if (exist != null) {
            // 存在则加数量
            exist.setQuantity(exist.getQuantity() + cart.getQuantity());
            cartService.updateById(exist);
        } else {
            // 不存在则新增
            cart.setCreateTime(LocalDateTime.now());
            cartService.save(cart);
        }
        return Result.success("成功放入珍宝箱");
    }

    // 2. 获取列表
    @GetMapping("/list")
    public Result<List<Cart>> list(@RequestParam Long userId) {
        // 直接调用你 Service 里写好的 getUserCart 方法
        // 它里面已经包含了填充商品名和图片的逻辑
        List<Cart> list = cartService.getUserCart(userId);
        return Result.success(list);
    }

    // 3. 删除
    @GetMapping("/delete")
    public Result<String> delete(@RequestParam Long id) {
        cartService.removeById(id);
        return Result.success("删除成功");
    }
}