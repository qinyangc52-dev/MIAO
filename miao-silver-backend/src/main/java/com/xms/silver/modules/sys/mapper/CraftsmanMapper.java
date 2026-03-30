package com.xms.silver.modules.sys.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xms.silver.modules.sys.entity.Craftsman;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface CraftsmanMapper extends BaseMapper<Craftsman> {}