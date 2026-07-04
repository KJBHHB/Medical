package system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "角色权限关系")
@TableName("T_ROLE_PERMISSION")
public class RolePermission implements Serializable {
    @Schema(description = "关系ID")
    @TableId(value = "RP_ID", type = IdType.AUTO)
    private Integer rpId;

    @Schema(description = "权限ID")
    @TableField("RP_PER_ID")
    private Integer rpPerId;

    @Schema(description = "角色名称")
    @TableField("RP_ROLE_NAME")
    @NotBlank(message = "角色名称不能为空")
    @Size(max = 50, message = "角色名称长度不能超过50")
    private String rpRoleName;
}