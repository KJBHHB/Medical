package system.listeners;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import system.domain.User;
import system.event.UserEvent;
@Component
public class LogUserListener {
    @EventListener(value = {UserEvent.class})
    public void onUserEvent(UserEvent userEvent) {
        User user=userEvent.getUser();
        switch (userEvent.getUserEventType()){
            case update:
                System.out.println("修改用户"+user.getUsername());
                break;
            case insert:
                System.out.println("新增用户"+user.getUsername());
                break;
            case delete:
                break;

        }

    }
}
