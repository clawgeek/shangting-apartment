package com.shangting.lease.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "图片信息")
public class GraphVo {

    @Schema(description = "图片id")
    private Long id;

    @Schema(description = "图片名称")
    private String name;

    @Schema(description = "图片地址")
    private String url;
}
