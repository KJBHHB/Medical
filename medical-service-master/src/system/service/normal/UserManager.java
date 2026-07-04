package system.service.normal;

import commons.data.DataPage;
import org.apache.commons.lang3.StringUtils;
import org.eclipse.jetty.util.StringUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import system.domain.User;
import system.event.UserEvent;
import system.persistence.IUserPersisitence;
import system.service.IUserManager;

import java.util.ArrayList;
import java.util.List;

@Service(IUserManager.ID)
@ConditionalOnProperty(name = IUserManager.SERVICE_TYPE,havingValue = "normal")
@Transactional(readOnly = true)
@CacheConfig(cacheNames = {
        IUserManager.ID
})
public class UserManager implements IUserManager, ApplicationEventPublisherAware {
    @Autowired
    private IUserPersisitence userPersisitence;
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    @Transactional(readOnly = false)
    @CacheEvict(allEntries = true, beforeInvocation = true)
    public void addOrUpdateUser(User user) {
        String username = user.getUsername();
        String userId=user.getUserId();
        
        // 检查是否是管理员类型的用户
        if (user.getUtype() != null && user.getUtype() == 1) {
            // 检查是否已经存在管理员用户
            List<User> adminUsers = this.userPersisitence.findUsersByUtype(1);
            if (!adminUsers.isEmpty()) {
                // 如果是更新操作，检查是否是已存在的管理员
                if (StringUtils.isNotBlank(userId)) {
                    User existingAdmin = adminUsers.stream()
                        .filter(u -> u.getUserId().equals(userId))
                        .findFirst()
                        .orElse(null);
                    if (existingAdmin == null) {
                        throw new IllegalArgumentException("系统只能有一个管理员账户");
                    }
                } else {
                    // 如果是新增操作，不允许创建新管理员
                    throw new IllegalArgumentException("系统只能有一个管理员账户");
                }
            }
        }
        
        String password = passwordEncoder.encode(user.getPassword());
        user.setPassword(password);
        User dbUser=null;
        UserEvent userEvent=null;
        if (StringUtils.isNotBlank(userId)){//修改
            dbUser=this.userPersisitence.getUserByName(username);
            Assert.notNull(dbUser,"to update user not found");
            // 不允许修改管理员的用户类型
            if (dbUser.getUtype() != null && dbUser.getUtype() == 1) {
                user.setUtype(1); // 确保管理员类型不变
            }
            BeanUtils.copyProperties(user,dbUser,"userId","username");
            userEvent=new UserEvent(dbUser, UserEvent.UserEventType.update);
        }else{//新增
            boolean isUserNameExist = this.userPersisitence.isUserNameExist(username);
            Assert.isTrue(!isUserNameExist,"username already exist");
            dbUser=user;
            userEvent=new UserEvent(dbUser, UserEvent.UserEventType.insert);
        }
        this.userPersisitence.saveUser(dbUser);
        this.applicationEventPublisher.publishEvent(userEvent);
    }

    @Override
    @Cacheable(key = "#root.methodName+#root.args[0]")
    public User getUserByName(String username) {
        return this.userPersisitence.getUserByName(username);
    }

    @Override
    @Cacheable(key = "#root.methodName+#root.args[0]")
    public boolean isUserNameExist(String username) {
        return this.userPersisitence.isUserNameExist(username);
    }

    @Override
    @Transactional(readOnly = false)
    @CacheEvict(allEntries = true, beforeInvocation = true)
    public void deleteUser(String[] usernames) {
        if (usernames == null || usernames.length == 0) {
            return;
        }
        
        // 检查要删除的用户中是否包含管理员
        List<User> usersToDelete = new ArrayList<>();
        for (String username : usernames) {
            User user = this.userPersisitence.getUserByName(username);
            if (user != null) {
                // 不允许删除管理员用户
                if (user.getUtype() != null && user.getUtype() == 1) {
                    throw new IllegalArgumentException("管理员账户不能删除");
                }
                usersToDelete.add(user);
            }
        }
        
        // 只删除非管理员用户
        if (!usersToDelete.isEmpty()) {
            String[] nonAdminUsernames = usersToDelete.stream()
                .map(User::getUsername)
                .toArray(String[]::new);
            this.userPersisitence.deleteUser(nonAdminUsernames);
        }
    }

    @Override
    @Cacheable(key = "#root.methodName+#root.args[0]+#root.args[1]")
    public DataPage<List<User>> finUser(int pageNumber, int pageSize) {
        return this.userPersisitence.findUser(pageNumber,pageSize);
    }

    @Override
    public List<String> findRoleNames(String username) {
        User user = this.userPersisitence.getUserByName(username);
        if (user == null) {
            return List.of();
        }
        // 根据用户类型返回对应的角色名称，添加ROLE_前缀以符合Spring Security要求
        switch (user.getUtype()) {
            case 1:
                return List.of("ROLE_ADMIN");
            case 2:
                return List.of("ROLE_DOCTOR");
            case 3:
                return List.of("ROLE_PATIENT");
            default:
                return List.of();
        }
    }

    @Override
    public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }
}
