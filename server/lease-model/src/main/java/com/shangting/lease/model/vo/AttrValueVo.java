package com.shangting.lease.model.vo;

import com.shangting.lease.model.entity.AttrValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "房间属性值（含属性名）")
public class AttrValueVo extends AttrValue {

    @Schema(description = "属性名")
    private String attrKeyName;
}
