package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "杂费名表")
@TableName("fee_key")
public class FeeKey extends BaseEntity {

    @Schema(description = "杂费名称，如物业费、网费")
    @TableField("name")
    private String name;
}
