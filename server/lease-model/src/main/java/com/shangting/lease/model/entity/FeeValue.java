package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "杂费值表")
@TableName("fee_value")
public class FeeValue extends BaseEntity {

    @Schema(description = "杂费值名称，如 200 元/月")
    @TableField("name")
    private String name;

    @Schema(description = "杂费金额")
    @TableField("amount")
    private BigDecimal amount;

    @Schema(description = "单位")
    @TableField("unit")
    private String unit;

    @Schema(description = "所属杂费名id")
    @TableField("fee_key_id")
    private Long feeKeyId;
}
