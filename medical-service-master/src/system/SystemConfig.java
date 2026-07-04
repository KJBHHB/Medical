package system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import system.persistence.mybatis.MybitsConfig;

@Configuration
@ComponentScan({
        "system.rest",
        "system.service",
        "system.listeners",
        "system.runner"


})
@Import({
        MybitsConfig.class
})

public class SystemConfig {
}