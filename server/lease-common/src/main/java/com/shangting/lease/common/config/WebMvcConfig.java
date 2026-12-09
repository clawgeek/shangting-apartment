package com.shangting.lease.common.config;

import com.shangting.lease.common.interceptor.AuthInterceptor;
import com.shangting.lease.common.util.JwtUtil;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    private final JwtUtil jwtUtil;

    public WebMvcConfig(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new AuthInterceptor(jwtUtil, "ADMIN"))
                .addPathPatterns("/admin/**")
                .excludePathPatterns("/admin/login", "/admin/captcha");

        registry.addInterceptor(new AuthInterceptor(jwtUtil, "APP"))
                .addPathPatterns("/app/user/**", "/app/appointment/**", "/app/agreement/**", "/app/history/**");
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}
