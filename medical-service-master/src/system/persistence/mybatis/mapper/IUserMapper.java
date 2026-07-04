package system.persistence.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import system.domain.User;

public interface IUserMapper extends BaseMapper<User> {
    void deleteUser(@Param("usernames")String[] usernames);
}
