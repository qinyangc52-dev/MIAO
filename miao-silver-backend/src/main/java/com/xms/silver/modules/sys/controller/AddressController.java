package com.xms.silver.modules.sys.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xms.silver.common.Result;
import com.xms.silver.modules.sys.entity.Address;
import com.xms.silver.modules.sys.service.IAddressService; // 如果报红，请创建对应的 Service 接口和实现类，或者直接用 MyBatis-Plus 的 IService
import com.xms.silver.modules.sys.service.impl.AddressServiceImpl; // 假设你已有
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// 注意：如果你还没创建 Service，请先用 MyBatis-Plus 生成器生成，或者手动创建。
// 为了演示方便，这里假设你已经有基本的 Service 结构 (和 User 类似)

@RestController
@RequestMapping("/address")
@CrossOrigin
public class AddressController {

    @Autowired
    private IAddressService addressService;

    // 1. 查询某人的所有地址
    @GetMapping("/list")
    public Result<List<Address>> list(@RequestParam Long userId) {
        LambdaQueryWrapper<Address> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Address::getUserId, userId);
        wrapper.orderByDesc(Address::getId); // 后加的排前面
        return Result.success(addressService.list(wrapper));
    }

    // 2. 新增或修改地址
    @PostMapping("/save")
    public Result<String> save(@RequestBody Address address) {
        addressService.saveOrUpdate(address);
        return Result.success("保存成功");
    }

    // 3. 删除地址
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        addressService.removeById(id);
        return Result.success("删除成功");
    }
}