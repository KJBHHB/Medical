package system.persistence.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import system.domain.Permission;

import java.util.List;

public interface IPermissionMapper extends BaseMapper<Permission> {
    /**
     * 根据角色名称查询权限列表
     * @param roleName 角色名称
     * @return 权限列表
     */
    List<Permission> findPermissionsByRoleName(@Param("roleName") String roleName);
}