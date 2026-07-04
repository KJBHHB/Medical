package system.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import system.domain.Permission;
import system.domain.RolePermission;

import java.util.List;

@Validated
public interface IPermissionManager {
    public static final String ID = "permissionManager";
    
    /**
     * 添加或更新权限
     * @param permission 权限对象
     */
    void addOrUpdatePermission(@Valid Permission permission);
    
    /**
     * 根据ID获取权限
     * @param permissionId 权限ID
     * @return 权限对象
     */
    Permission getPermissionById(Integer permissionId);
    
    /**
     * 获取所有权限列表
     * @return 权限列表
     */
    List<Permission> getAllPermissions();
    
    /**
     * 删除权限
     * @param permissionIds 权限ID数组
     */
    void deletePermissions(Integer[] permissionIds);
    
    /**
     * 为角色分配权限
     * @param roleName 角色名称
     * @param permissionIds 权限ID列表
     */
    void assignPermissionsToRole(@NotBlank(message = "角色名称不能为空") String roleName, List<Integer> permissionIds);
    
    /**
     * 获取角色的权限列表
     * @param roleName 角色名称
     * @return 权限列表
     */
    List<Permission> getPermissionsByRoleName(@NotBlank(message = "角色名称不能为空") String roleName);
    
    /**
     * 获取用户的权限列表
     * @param username 用户名
     * @return 权限列表
     */
    List<Permission> getPermissionsByUsername(@NotBlank(message = "用户名不能为空") String username);
    
    /**
     * 检查用户是否有指定权限
     * @param username 用户名
     * @param permissionName 权限名称
     * @return 是否有权限
     */
    boolean hasPermission(@NotBlank(message = "用户名不能为空") String username, @NotBlank(message = "权限名称不能为空") String permissionName);
}