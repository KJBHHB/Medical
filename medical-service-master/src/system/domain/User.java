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
@Schema(description = "用户")
@TableName("T_USER")
public class User implements Serializable {
    @Schema(description = "用户ID")
    @TableId(value = "USER_ID",type = IdType.ASSIGN_UUID)
    private String userId;

    @Schema(description = "用户名")
    @TableField("USERNAME")
    @NotBlank(message = "{system.domain.user.username.not-blank}")
    @Size(max = 50,message = "{system.domain.user.username.size}")
    private String username;

    @Schema(description = "密码")
    @TableField("PASSWORD")
    @NotBlank(message = "{system.domain.user.password.not-blank}")
    @Size(max = 50,message = "{system.domain.user.password.size}")
    private String password;

    @Schema(description = "姓名")
    @TableField("FULL_NAME")
    @NotBlank(message = "{system.domain.user.fullName.not-blank}")
    @Size(max = 20,message = "{system.domain.user.fullName.size}")
    private String fullName;

    @Schema(description = "用户类型：1-用户管理员，2-医生，3-患者")
    @TableField("UTYPE")
    private Integer utype;
}
