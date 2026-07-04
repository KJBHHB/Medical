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
@Schema(description = "权限")
@TableName("T_PERMISSION")
public class Permission implements Serializable {
    @Schema(description = "权限ID")
    @TableId(value = "PER_ID", type = IdType.AUTO)
    private Integer perId;

    @Schema(description = "权限级别")
    @TableField("PER_LEVEL")
    private Integer perLevel;

    @Schema(description = "权限名称")
    @TableField("PER_NAME")
    @NotBlank(message = "权限名称不能为空")
    @Size(max = 100, message = "权限名称长度不能超过100")
    private String perName;

    @Schema(description = "权限路径")
    @TableField("PER_PATH")
    @Size(max = 200, message = "权限路径长度不能超过200")
    private String perPath;

    @Schema(description = "父权限ID")
    @TableField("PER_PID")
    private Integer perPid;

    @Schema(description = "权限标题")
    @TableField("PER_TITLE")
    @Size(max = 100, message = "权限标题长度不能超过100")
    private String perTitle;
}