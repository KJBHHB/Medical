package commons.mvc;

import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.lang.reflect.Method;

@Configuration
public class MvcConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        CorsRegistration corsRegistration=registry.addMapping("/**");
        corsRegistration.allowPrivateNetwork(true);
        corsRegistration.exposedHeaders(CorsConfiguration.ALL);
        corsRegistration.allowCredentials(true);
        corsRegistration.allowedMethods(CorsConfiguration.ALL);
        corsRegistration.allowedOriginPatterns(CorsConfiguration.ALL);
        corsRegistration.allowedHeaders(CorsConfiguration.ALL);
    }

    @Bean
    public GlobalExceptionHandler globalExceptionHandler(){
        return new GlobalExceptionHandler();
    }
}
