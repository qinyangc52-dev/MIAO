package com.xms.silver.modules.sys.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xms.silver.modules.sys.entity.Address;
import com.xms.silver.modules.sys.mapper.AddressMapper;
import com.xms.silver.modules.sys.service.IAddressService;
import org.springframework.stereotype.Service;

@Service
public class AddressServiceImpl extends ServiceImpl<AddressMapper, Address> implements IAddressService {
    // 继承 ServiceImpl 后，所有的增删改查逻辑都自动实现好了
    // 泛型 <AddressMapper, Address> 告诉它用哪个 Mapper 操作哪个实体
}