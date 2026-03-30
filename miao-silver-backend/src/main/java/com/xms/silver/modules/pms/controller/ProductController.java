package com.xms.silver.modules.pms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xms.silver.common.Result;
import com.xms.silver.modules.pms.entity.Product;
import com.xms.silver.modules.pms.mapper.ProductMapper;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

// ✅ 这里的名字是为了防止和旧文件冲突
@RestController("pmsProductController")
@RequestMapping("/pms/product")
@CrossOrigin
public class ProductController extends ServiceImpl<ProductMapper, Product> {

    // 1. 【列表查询】支持分页 + 搜索
    // 1. 【列表查询】支持分页 + 搜索 + 分类筛选 (修改了这里)
    @GetMapping("/list")
    public Result<?> list(@RequestParam(required = false) Integer page,
                          @RequestParam(required = false) Integer size,
                          @RequestParam(required = false) String name,
                          @RequestParam(required = false) Long categoryId) { // ✅ 新增 categoryId 参数

        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        // 模糊搜索
        wrapper.like(name != null && !name.isEmpty(), Product::getName, name);
        // ✅ 分类筛选：如果前端传了 categoryId，就只查这个分类的
        wrapper.eq(categoryId != null, Product::getCategoryId, categoryId);

        // 只查上架的
        wrapper.eq(Product::getStatus, 1);
        // 按 ID 倒序
        wrapper.orderByDesc(Product::getId);

        if (page != null && size != null) {
            Page<Product> productPage = new Page<>(page, size);
            return Result.success(this.page(productPage, wrapper));
        } else {
            return Result.success(this.list(wrapper));
        }
    }

    // 2. 【核心修复】获取商品详情
    // 之前我写成了 /detail/{id}，导致前端 ?id=1 访问不到
    // 现在改回 @RequestParam，完美兼容你的旧代码！
    @GetMapping("/detail")
    public Result<Product> detail(@RequestParam Long id) {
        Product product = this.getById(id);
        if (product != null) {
            return Result.success(product);
        }
        return Result.error("商品不存在");
    }

    // 3. 【新增/修改】整合了你旧代码里的图片默认值逻辑
    @PostMapping("/save") // 旧接口叫 /add，前端如果叫 /add 请告诉我，我也可以加一个 /add 的映射
    public Result<String> saveProduct(@RequestBody Product product) {
        // 如果是新增
        if (product.getId() == null) {
            product.setCreateTime(LocalDateTime.now());
        }

        // 还原你之前的逻辑：如果没有图片，给默认图
        if (product.getMainImage() == null || product.getMainImage().isEmpty()) {
            product.setMainImage("https://cube.elemecdn.com/e/fd/0fc7d20532fdaf769a25683617711png.png");
        }

        boolean success = this.saveOrUpdate(product);
        return success ? Result.success("保存成功") : Result.error("保存失败");
    }

    // 为了兼容旧前端可能调用的 /add 接口，做一个转发或者别名
    @PostMapping("/add")
    public Result<String> add(@RequestBody Product product) {
        return this.saveProduct(product);
    }

    // 4. 【删除】
    // 标准 RESTful 删除
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean success = this.removeById(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }

    // 兼容旧前端可能使用的 GET 删除 (不推荐但为了不报错先加上)
    @GetMapping("/delete")
    public Result<String> deleteByGet(@RequestParam Long id) {
        boolean success = this.removeById(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }
}