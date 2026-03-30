package com.xms.silver.modules.sys.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xms.silver.common.Result;
import com.xms.silver.modules.sys.entity.Banner;
import com.xms.silver.modules.sys.mapper.BannerMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/sys/banner")
@CrossOrigin
public class BannerController extends ServiceImpl<BannerMapper, Banner> {

    // 1. 获取列表
    @GetMapping("/list")
    public Result<List<Banner>> list(@RequestParam(required = false) Integer status) {
        LambdaQueryWrapper<Banner> wrapper = new LambdaQueryWrapper<>();
        if (status != null) {
            wrapper.eq(Banner::getStatus, status);
        }
        // 按 sort 字段倒序
        wrapper.orderByDesc(Banner::getSort).orderByDesc(Banner::getId);
        return Result.success(this.list(wrapper));
    }

    // 2. 【修改点在此】保存或修改
    // 方法名从 'save' 改成了 'saveBanner'，避免和父类的 save() 冲突
    // @PostMapping 里的地址依然是 "/save"，所以前端不用改
    @PostMapping("/save")
    public Result<String> saveBanner(@RequestBody Banner banner) {
        this.saveOrUpdate(banner);
        return Result.success("保存成功");
    }

    // 3. 删除
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        this.removeById(id);
        return Result.success("删除成功");
    }
}