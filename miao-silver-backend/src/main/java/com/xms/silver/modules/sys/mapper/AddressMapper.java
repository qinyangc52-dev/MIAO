package com.xms.silver.modules.sys.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xms.silver.modules.sys.entity.Address;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AddressMapper extends BaseMapper<Address> {
    // MyBatis-Plus 会自动帮你实现基础的 SQL，这里留空就行
}