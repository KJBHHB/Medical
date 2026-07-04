package app;

import commons.async.AsyncConfig;
import commons.mvc.MvcConfig;
import commons.security.SecurityConfig;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import system.SystemConfig;

import java.text.MessageFormat;

@SpringBootApplication
@Import({
        MvcConfig.class,
        SecurityConfig.class,
        AsyncConfig.class,
        SystemConfig.class
})
@EnableAsync(proxyTargetClass = true)
@EnableScheduling
@EnableCaching
public class MedicalApp implements ApplicationRunner, ApplicationContextAware {
    private ApplicationContext applicationContext;
    @Value("${spring.application.name}")
    private String applicationName;
    public static void main(String[] args) {
        SpringApplication.run(MedicalApp.class, args);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String port=applicationContext.getEnvironment().getProperty("server.port");
        String message=MessageFormat.format("医疗应用启动，端口号：{0},应用名：{1}",port,applicationName);
        System.out.println(message);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }
}