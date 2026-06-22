package com.itheima.config;

import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //注册自定义拦截器对象
        //registry.addInterceptor(tokenInterceptor)
          //   .addPathPatterns("/**") //设置拦截器拦截的请求路径（ /** 表示拦截所有请求） //若要屏蔽拦截器，则注释此行代码

            //    .excludePathPatterns("/login");//设置不拦截的请求路径
    }
    // 新增全局跨域配置，解决前后端联调跨域阻断
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .maxAge(3600);
    }
}
