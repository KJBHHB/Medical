package system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "医保政策")
@TableName("T_MEDICAL_POLICY")
public class MedicalPolicy implements Serializable {
    @Schema(description = "所属城市编号")
    @TableField("CITY_NUMBER")
    private String cityNumber;

    @Schema(description = "医保政策信息表ID")
    @TableId(value = "ID", type = IdType.AUTO)
    private Long id;

    @Schema(description = "简介")
    @TableField("MESSAGE")
    private String message;

    @Schema(description = "政策标题")
    @TableField("TITLE")
    private String title;

    @Schema(description = "创建时间")
    @TableField("CREATE_TIME")
    private String createTime;

    @Schema(description = "更新时间")
    @TableField("UPDATE_TIME")
    private String updateTime;
}