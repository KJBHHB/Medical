package system.persistence.mybatis.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import system.domain.RolePermission;

import java.util.List;

public interface IRolePermissionMapper extends BaseMapper<RolePermission> {
    /**
     * 根据角色名称查询角色权限关系列表
     * @param roleName 角色名称
     * @return 角色权限关系列表
     */
    List<RolePermission> findByRoleName(@Param("roleName") String roleName);
    
    /**
     * 根据权限ID删除角色权限关系
     * @param permissionId 权限ID
     */
    void deleteByPermissionId(@Param("permissionId") Integer permissionId);
    
    /**
     * 根据角色名称删除角色权限关系
     * @param roleName 角色名称
     */
    void deleteByRoleName(@Param("roleName") String roleName);
}