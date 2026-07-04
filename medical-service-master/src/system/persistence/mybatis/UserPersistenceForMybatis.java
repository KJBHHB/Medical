package system.persistence.mybatis;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import commons.data.DataPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import system.domain.User;
import system.persistence.IUserPersisitence;
import system.persistence.mybatis.mapper.IUserMapper;

import java.util.List;

@Repository
public class UserPersistenceForMybatis implements IUserPersisitence {
    @Autowired
    private IUserMapper userMapper;

    @Override
    public void saveUser(User user) {
        this.userMapper.insertOrUpdate(user);

    }

    @Override
    public User getUserByName(String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("USERNAME",username);
        return this.userMapper.selectOne(queryWrapper);
    }

    @Override
    public boolean isUserNameExist(String username) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("USERNAME",username);
        return this.userMapper.exists(queryWrapper);
    }

    @Override
    public void deleteUser(String[] usernames) {
        this.userMapper.deleteUser(usernames);

    }

    @Override
    public DataPage<List<User>> findUser(int pageNumber, int pageSize) {
        Page page = new Page(pageNumber,pageSize);
        page.addOrder(OrderItem.desc("USER_ID"));
        Page result=this.userMapper.selectPage(page,null);
        return  DataPage.createDataPage(result.getRecords(),pageNumber,pageSize,result.getTotal());
    }

    @Override
    public List<User> findUsersByUtype(Integer utype) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("UTYPE", utype);
        return this.userMapper.selectList(queryWrapper);
    }
}
