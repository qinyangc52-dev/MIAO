package com.xms.silver.modules.pms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xms.silver.modules.pms.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository; // 👈 记得导入这个包

// ✅ 这里的 "pmsProductMapper" 就是我们给它起的唯一代号，防止和旧的冲突
@Mapper
@Repository("pmsProductMapper")
public interface ProductMapper extends BaseMapper<Product> {
    // 保持空着就行
}