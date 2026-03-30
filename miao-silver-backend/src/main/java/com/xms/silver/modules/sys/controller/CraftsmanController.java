package com.xms.silver.modules.sys.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xms.silver.common.Result;
import com.xms.silver.modules.sys.entity.Craftsman;
import com.xms.silver.modules.sys.mapper.CraftsmanMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/sys/craftsman")
@CrossOrigin
public class CraftsmanController extends ServiceImpl<CraftsmanMapper, Craftsman> {

    // 1. 获取大师列表
    // ✅ 修改点：方法名从 list() 改为 listCraftsman()，避免和父类冲突
    @GetMapping("/list")
    public Result<List<Craftsman>> listCraftsman() {
        LambdaQueryWrapper<Craftsman> wrapper = new LambdaQueryWrapper<>();
        // 按排序字段 sort 倒序，sort 一样则按 id 正序
        wrapper.orderByDesc(Craftsman::getSort).orderByAsc(Craftsman::getId);
        return Result.success(this.list(wrapper));
    }

    // 2. 【后台用】保存大师信息
    // ✅ 建议：这里也改个名，比如 saveCraftsman，虽然 save 目前可能没冲突，但养成习惯更好
    @PostMapping("/save")
    public Result<String> saveCraftsman(@RequestBody Craftsman craftsman) {
        this.saveOrUpdate(craftsman);
        return Result.success("保存成功");
    }

    // 3. 【后台用】删除
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        this.removeById(id);
        return Result.success("删除成功");
    }
}