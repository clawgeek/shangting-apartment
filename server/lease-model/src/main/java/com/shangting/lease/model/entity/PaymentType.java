package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "支付方式表")
@TableName("payment_type")
public class PaymentType extends BaseEntity {

    @Schema(description = "支付方式名称，如押一付三")
    @TableField("name")
    private String name;

    @Schema(description = "每次支付租期数")
    @TableField("pay_in_advance")
    private Integer payInAdvance;

    @Schema(description = "附加信息")
    @TableField("additional_info")
    private String additionalInfo;
}
