package system.domain.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "医保政策查询参数")
public class MedicalPolicyQuery {
    @Schema(description = "页码")
    private int pageNumber = 1;

    @Schema(description = "每页条数")
    private int pageSize = 10;

    @Schema(description = "偏移量")
    private int offset;

    @Schema(description = "关键字查询（政策名称、描述）")
    private String keyword;

    @Schema(description = "城市编号")
    private String cityNumber;
}