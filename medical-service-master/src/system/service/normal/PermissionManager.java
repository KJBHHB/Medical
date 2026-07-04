package system.service.normal;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import system.domain.Permission;
import system.domain.RolePermission;
import system.domain.User;
import system.persistence.mybatis.mapper.IPermissionMapper;
import system.persistence.mybatis.mapper.IRolePermissionMapper;
import system.service.IPermissionManager;
import system.service.IUserManager;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service(IPermissionManager.ID)
@ConditionalOnProperty(name = IUserManager.SERVICE_TYPE, havingValue = "normal")
@Transactional(readOnly = true)
@CacheConfig(cacheNames = {
        IPermissionManager.ID
})
public class PermissionManager implements IPermissionManager {
    
    @Autowired
    private IPermissionMapper permissionMapper;
    
    @Autowired
    private IRolePermissionMapper rolePermissionMapper;
    
    @Autowired
    private IUserManager userManager;
    
    @Override
    @Transactional(readOnly = false)
    @CacheEvict(allEntries = true, beforeInvocation = true)
    public void addOrUpdatePermission(Permission permission) {
        Assert.notNull(permission, "权限对象不能为空");
        
        if (permission.getPerId() != null) {
            // 检查权限是否存在
            Permission dbPermission = permissionMapper.selectById(permission.getPerId());
            if (dbPermission != null) {
                // 存在则更新
                permissionMapper.updateById(permission);
            } else {
                // 不存在则插入
                permissionMapper.insert(permission);
            }
        } else {
            // 无ID则新增权限
            permissionMapper.insert(permission);
        }
    }
    
    @Override
    @Cacheable(key = "#root.methodName + #root.args[0]")
    public Permission getPermissionById(Integer permissionId) {
        return permissionMapper.selectById(permissionId);
    }
    
    @Override
    @Cacheable(key = "#root.methodName")
    public List<Permission> getAllPermissions() {
        return permissionMapper.selectList(null);
    }
    
    @Override
    @Transactional(readOnly = false)
    @CacheEvict(allEntries = true, beforeInvocation = true)
    public void deletePermissions(Integer[] permissionIds) {
        Assert.notEmpty(permissionIds, "权限ID数组不能为空");
        
        // 先删除角色权限关联关系
        for (Integer permissionId : permissionIds) {
            rolePermissionMapper.deleteByPermissionId(permissionId);
        }
        
        // 再删除权限
        for (Integer permissionId : permissionIds) {
            permissionMapper.deleteById(permissionId);
        }
    }
    
    @Override
    @Transactional(readOnly = false)
    @CacheEvict(allEntries = true, beforeInvocation = true)
    public void assignPermissionsToRole(String roleName, List<Integer> permissionIds) {
        Assert.hasText(roleName, "角色名称不能为空");
        
        // 先删除该角色原有的所有权限关联
        rolePermissionMapper.deleteByRoleName(roleName);
        
        // 如果有权限ID列表，则添加新的关联
        if (permissionIds != null && !permissionIds.isEmpty()) {
            for (Integer permissionId : permissionIds) {
                // 验证权限是否存在
                Permission permission = permissionMapper.selectById(permissionId);
                Assert.notNull(permission, "权限ID不存在: " + permissionId);
                
                RolePermission rolePermission = new RolePermission();
                rolePermission.setRpPerId(permissionId);
                rolePermission.setRpRoleName(roleName);
                rolePermissionMapper.insert(rolePermission);
            }
        }
    }
    
    @Override
    @Cacheable(key = "#root.methodName + #root.args[0]")
    public List<Permission> getPermissionsByRoleName(String roleName) {
        return permissionMapper.findPermissionsByRoleName(roleName);
    }
    
    @Override
    @Cacheable(key = "#root.methodName + #root.args[0]")
    public List<Permission> getPermissionsByUsername(String username) {
        User user = userManager.getUserByName(username);
        Assert.notNull(user, "用户不存在: " + username);
        
        // 根据用户类型获取角色名称
        String roleName = getUserRoleName(user.getUtype());
        
        return permissionMapper.findPermissionsByRoleName(roleName);
    }
    
    @Override
    @Cacheable(key = "#root.methodName + #root.args[0] + #root.args[1]")
    public boolean hasPermission(String username, String permissionName) {
        List<Permission> permissions = getPermissionsByUsername(username);
        return permissions.stream()
                .anyMatch(permission -> Objects.equals(permission.getPerName(), permissionName));
    }
    
    /**
     * 根据用户类型获取角色名称
     * @param utype 用户类型（1-管理员，2-医生，3-患者）
     * @return 角色名称
     */
    private String getUserRoleName(Integer utype) {
        switch (utype) {
            case 1:
                return "ADMIN";
            case 2:
                return "DOCTOR";
            case 3:
                return "PATIENT";
            default:
                throw new IllegalArgumentException("无效的用户类型: " + utype);
        }
    }
}