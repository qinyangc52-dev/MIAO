package com.xms.silver.modules.product.controller;

import com.xms.silver.common.Result;
import com.xms.silver.modules.product.entity.Product;
import com.xms.silver.modules.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RestController
//@RequestMapping("/pms/product")
@CrossOrigin // 允许跨域
public class ProductController {

    @Autowired
    private ProductService productService;

    // 查询所有商品列表
    @GetMapping("/list")
    public Result<List<Product>> list() {
        List<Product> list = productService.list();
        return Result.success(list);
    }

    // 后面我们再加“新增商品”的接口
    // 新增商品接口
    @PostMapping("/add")
    public Result<String> add(@RequestBody Product product) {
        // 设置初始状态
        product.setCreateTime(java.time.LocalDateTime.now());
        // 如果没有图片，给个默认图
        if (product.getMainImage() == null || product.getMainImage().isEmpty()) {
            product.setMainImage("https://cube.elemecdn.com/e/fd/0fc7d20532fdaf769a25683617711png.png");
        }

        boolean success = productService.save(product);
        if (success) {
            return Result.success("发布成功");
        }
        return Result.error("发布失败");
    }

    @GetMapping("/delete")
    public Result<String> delete(@RequestParam Long id) {
        boolean success = productService.removeById(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    // ... 原有的 imports ...

    // 根据ID获取商品详情
    // 访问路径: /pms/product/detail?id=1
    @GetMapping("/detail")
    public Result<Product> getDetail(@RequestParam Long id) {
        Product product = productService.getById(id);
        if (product != null) {
            return Result.success(product);
        }
        return Result.error("商品不存在");
    }
}