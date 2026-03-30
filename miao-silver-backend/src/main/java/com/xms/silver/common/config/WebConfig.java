package com.xms.silver.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 映射规则：/files/** -> C:/Miao/uploads/
        // 注意：最后的 / 不能少，file: 协议头也不能少
        registry.addResourceHandler("/files/**")
                .addResourceLocations("file:C:/Miao/uploads/");
    }
}