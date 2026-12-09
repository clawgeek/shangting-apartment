package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "租期表")
@TableName("lease_term")
public class LeaseTerm extends BaseEntity {

    @Schema(description = "租期数量")
    @TableField("month_count")
    private Integer monthCount;

    @Schema(description = "租期单位：月/天")
    @TableField("unit")
    private String unit;
}
