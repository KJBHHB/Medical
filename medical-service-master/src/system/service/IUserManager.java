package system.service;

import commons.data.DataPage;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import system.domain.User;

import java.util.List;
@Validated
public interface IUserManager {
    public static final String ID = "userManager";
    public static final String SERVICE_TYPE = "medical.system.service.type";
    void addOrUpdateUser(@Valid User user);

    User getUserByName(@NotBlank(message ="{system.domain.user.username.not-blank}") String username);

    boolean isUserNameExist(@NotBlank(message ="{system.domain.user.username.not-blank}") String username);

    void deleteUser(String[]usernames);

    DataPage<List<User>> finUser(int pageNumber, int pageSize);

    List<String> findRoleNames(String username);
}
