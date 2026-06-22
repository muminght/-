package com.itheima;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication(scanBasePackages = {"com.itheima.service",
        "com.itheima.controller",
        "com.itheima.config",
        "com.itheima.interceptor",
        "com.itheima.utils"
})
@MapperScan("com.itheima.mapper")
@ServletComponentScan // 开启 @WebFilter、@WebServlet 等 Servlet 组件的扫描
// 新增开启配置属性扫描

public class TliasWebManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(TliasWebManagementApplication.class, args);
    }
}