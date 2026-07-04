package system.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import system.domain.Permission;
import system.service.IPermissionManager;

import java.util.*;
import java.util.stream.Collectors;

@Component
@Order(2) // 确保在其他Runner之后执行
public class PermissionInitRunner implements ApplicationRunner {
    
    @Autowired
    private IPermissionManager permissionManager;
    
    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 恢复权限初始化，使用从1开始的自增数字ID
        List<Permission> existingPermissions = permissionManager.getAllPermissions();
        if (existingPermissions.isEmpty()) {
            System.out.println("开始初始化基础权限数据...");
            initBasicPermissions();
            System.out.println("权限初始化完成。");
        } else {
            System.out.println("权限数据已存在，跳过初始化。");
        }
    }
    
    /**
     * 初始化基础权限数据
     */
    private void initBasicPermissions() {
        // 管理员权限
        List<Permission> adminPermissions = new ArrayList<>();
        
        // 系统管理权限
        Permission systemManage = createPermission("SYSTEM_MANAGE", "/system/**", "系统管理", 1, null);
        adminPermissions.add(systemManage);
        
        Permission userManage = createPermission("USER_MANAGE", "/system/users/**", "用户管理", 2, systemManage.getPerId());
        adminPermissions.add(userManage);
        
        Permission permissionManage = createPermission("PERMISSION_MANAGE", "/api/permissions/**", "权限管理", 2, systemManage.getPerId());
        adminPermissions.add(permissionManage);
        
        // 医生权限
        List<Permission> doctorPermissions = new ArrayList<>();
        
        Permission patientInfoView = createPermission("PATIENT_INFO_VIEW", "/api/patients/view/**", "查看患者信息", 1, null);
        doctorPermissions.add(patientInfoView);
        
        Permission diagnosisCreate = createPermission("DIAGNOSIS_CREATE", "/api/diagnosis/create", "创建诊断", 1, null);
        doctorPermissions.add(diagnosisCreate);
        
        Permission prescriptionCreate = createPermission("PRESCRIPTION_CREATE", "/api/prescription/create", "开处方", 1, null);
        doctorPermissions.add(prescriptionCreate);
        
        // 患者权限
        List<Permission> patientPermissions = new ArrayList<>();
        
        Permission selfInfoView = createPermission("SELF_INFO_VIEW", "/api/users/self", "查看个人信息", 1, null);
        patientPermissions.add(selfInfoView);
        
        Permission appointmentCreate = createPermission("APPOINTMENT_CREATE", "/api/appointments/create", "创建预约", 1, null);
        patientPermissions.add(appointmentCreate);
        
        Permission prescriptionView = createPermission("SELF_PRESCRIPTION_VIEW", "/api/prescriptions/self", "查看自己的处方", 1, null);
        patientPermissions.add(prescriptionView);
        
        // 保存所有权限
        List<Permission> allPermissions = new ArrayList<>();
        allPermissions.addAll(adminPermissions);
        allPermissions.addAll(doctorPermissions);
        allPermissions.addAll(patientPermissions);
        
        for (Permission permission : allPermissions) {
            permissionManager.addOrUpdatePermission(permission);
        }
        
        // 为角色分配权限
        assignPermissionsToRoles(adminPermissions, doctorPermissions, patientPermissions);
    }
    
    private int permissionIdCounter = 1;
    
    /**
     * 创建权限对象
     */
    private Permission createPermission(String name, String path, String title, Integer level, Integer pid) {
        Permission permission = new Permission();
        // 使用简单的数字ID，确保不会超出数据库字段长度
        permission.setPerId(permissionIdCounter++);
        permission.setPerName(name);
        permission.setPerPath(path);
        permission.setPerTitle(title);
        permission.setPerLevel(level);
        permission.setPerPid(pid);
        return permission;
    }
    
    /**
     * 为角色分配权限
     */
    private void assignPermissionsToRoles(List<Permission> adminPermissions, List<Permission> doctorPermissions, List<Permission> patientPermissions) {
        // 为管理员分配所有权限
        List<Integer> adminPermissionIds = adminPermissions.stream()
                .map(Permission::getPerId)
                .collect(Collectors.toList());
        permissionManager.assignPermissionsToRole("ADMIN", adminPermissionIds);
        
        // 为医生分配医生权限
        List<Integer> doctorPermissionIds = doctorPermissions.stream()
                .map(Permission::getPerId)
                .collect(Collectors.toList());
        permissionManager.assignPermissionsToRole("DOCTOR", doctorPermissionIds);
        
        // 为患者分配患者权限
        List<Integer> patientPermissionIds = patientPermissions.stream()
                .map(Permission::getPerId)
                .collect(Collectors.toList());
        permissionManager.assignPermissionsToRole("PATIENT", patientPermissionIds);
    }
}