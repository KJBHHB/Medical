package system.listeners;

import org.apache.commons.lang3.time.DateFormatUtils;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import system.domain.User;
import system.event.UserEvent;

import java.util.Date;

@Component
public class MailListener {
    @EventListener(value = {UserEvent.class},condition = "#root.event().userEventType==T(system.event.UserEvent.UserEventType).insert")
    @Async
    public void onUserEvent(UserEvent userEvent) throws InterruptedException {
        User user=userEvent.getUser();
        System.out.println("开始发送邮件"+user.getUsername());
        Thread.sleep(5000);
        System.out.println("邮件发送完毕"+ DateFormatUtils.format(new Date(), "yyyy-MM-dd HH:mm:ss:SSS"));
    }
}
