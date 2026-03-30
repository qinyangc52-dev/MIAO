package com.xms.silver.modules.order.controller;

import com.xms.silver.common.Result;
import com.xms.silver.modules.order.entity.Order;
import com.xms.silver.modules.order.service.OrderService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/oms/order")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/submit")
    public Result<String> submit(@RequestBody OrderSubmitDTO dto) {
        // 前端传分开的，后端 Service 里拼接
        String orderNo = orderService.createOrder(dto.getUserId(), dto.getName(), dto.getAddress(), dto.getPhone());
        return Result.success(orderNo);
    }

    @Data
    static class OrderSubmitDTO {
        private Long userId;
        private String name;
        private String phone;
        private String address;
    }

    // ...

    // 【新增】查询我的订单列表
    @GetMapping("/list")
    public Result<List<Order>> list(@RequestParam Long userId) {
        List<Order> list = orderService.getUserOrders(userId);
        return Result.success(list);
    }


    // ... 原有代码 ...

    // 【新增】管理员：查询所有订单列表
    @GetMapping("/admin/list")
    public Result<List<Order>> adminList() {
        List<Order> list = orderService.getAllOrders();
        return Result.success(list);
    }

    // 【新增】管理员：发货
    @PostMapping("/admin/ship")
    public Result<String> ship(@RequestParam Long orderId) {
        orderService.shipOrder(orderId);
        return Result.success("发货成功");
    }
}