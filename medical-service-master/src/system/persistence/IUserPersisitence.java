package system.persistence;

import commons.data.DataPage;
import system.domain.User;

import java.util.List;

public interface IUserPersisitence {
    void saveUser(User user);
    User getUserByName(String username);
    boolean isUserNameExist(String username);
    void deleteUser(String[] usernames);
    DataPage<List<User>> findUser(int pageNumber, int pageSize);
    List<User> findUsersByUtype(Integer utype);
}
