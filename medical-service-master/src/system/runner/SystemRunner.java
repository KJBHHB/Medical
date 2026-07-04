package system.runner;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import system.domain.User;
import system.service.IUserManager;

@Component
@ConfigurationProperties(prefix = "medical.system")
public class SystemRunner implements ApplicationRunner {
    @Getter @Setter
    private  User user;
    @Autowired
    private IUserManager userManager;
    @Override
    public void run(ApplicationArguments args) throws Exception {
        String username = user.getUsername();
        if(!this.userManager.isUserNameExist(username)){
            this.userManager.addOrUpdateUser(this.user);
        }
    }
}
