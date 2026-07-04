package system.service.normal;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class UserTask {
    @Scheduled(cron = "${medical.system.service.userTask.cron}")
    @Async
    public void userTask() {
        System.out.println("userTask");
    }
}
