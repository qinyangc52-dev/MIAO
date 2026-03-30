package com.xms.silver.modules.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xms.silver.modules.sys.entity.Address;

public interface IAddressService extends IService<Address> {
    // 这里继承了 IService，就自动有了 save, update, remove, list 等方法定义
}