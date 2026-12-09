package com.shangting.lease.model.vo;

import com.shangting.lease.model.entity.FeeValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "杂费值（含杂费名）")
public class FeeValueVo extends FeeValue {

    @Schema(description = "杂费名")
    private String feeKeyName;
}
