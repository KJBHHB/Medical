package system.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import system.domain.Permission;
import system.service.IPermissionManager;

import java.util.List;

@RestController
@RequestMapping("/api/permissions")
@Tag(name = "权限管理", description = "权限相关的接口")
public class PermissionController {
    
    @Autowired
    private IPermissionManager permissionManager;
    
    @Operation(summary = "添加或更新权限")
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> addOrUpdatePermission(@RequestBody Permission permission) {
        permissionManager.addOrUpdatePermission(permission);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    
    @Operation(summary = "获取所有权限")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Permission>> getAllPermissions() {
        List<Permission> permissions = permissionManager.getAllPermissions();
        return ResponseEntity.ok(permissions);
    }
    
    @Operation(summary = "根据ID获取权限")
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Permission> getPermissionById(@PathVariable("id") Integer permissionId) {
        Permission permission = permissionManager.getPermissionById(permissionId);
        return permission != null ? ResponseEntity.ok(permission) : ResponseEntity.notFound().build();
    }
    
    @Operation(summary = "删除权限")
    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePermissions(@RequestParam Integer[] ids) {
        permissionManager.deletePermissions(ids);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(summary = "为角色分配权限")
    @PostMapping("/assign")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> assignPermissionsToRole(
            @RequestParam String roleName, 
            @RequestBody List<Integer> permissionIds) {
        permissionManager.assignPermissionsToRole(roleName, permissionIds);
        return ResponseEntity.ok().build();
    }
    
    @Operation(summary = "获取角色的权限")
    @GetMapping("/role/{roleName}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Permission>> getPermissionsByRoleName(@PathVariable String roleName) {
        List<Permission> permissions = permissionManager.getPermissionsByRoleName(roleName);
        return ResponseEntity.ok(permissions);
    }
    
    @Operation(summary = "获取用户的权限")
    @GetMapping("/user/{username}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Permission>> getPermissionsByUsername(@PathVariable String username) {
        List<Permission> permissions = permissionManager.getPermissionsByUsername(username);
        return ResponseEntity.ok(permissions);
    }
    
    @Operation(summary = "检查用户是否有指定权限")
    @GetMapping("/check")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Boolean> checkPermission(
            @RequestParam String username, 
            @RequestParam String permissionName) {
        boolean hasPermission = permissionManager.hasPermission(username, permissionName);
        return ResponseEntity.ok(hasPermission);
    }
}