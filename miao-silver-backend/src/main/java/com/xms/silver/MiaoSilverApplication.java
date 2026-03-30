package com.xms.silver;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.xms.silver.modules.*.mapper") // 扫描所有模块的 Mapper 接口
public class MiaoSilverApplication {

    public static void main(String[] args) {
        SpringApplication.run(MiaoSilverApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  苗族银饰系统启动成功   ლ(´😋`ლ)ﾞ");
    }
}