package com.xms.silver.modules.product.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xms.silver.modules.product.entity.Product;
import com.xms.silver.modules.product.mapper.ProductMapper;
import com.xms.silver.modules.product.service.ProductService;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {
}