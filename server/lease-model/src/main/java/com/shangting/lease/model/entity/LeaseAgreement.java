package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shangting.lease.model.enums.LeaseSourceType;
import com.shangting.lease.model.enums.LeaseStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "租约信息表")
@TableName("lease_agreement")
public class LeaseAgreement extends BaseEntity {

    @Schema(description = "承租人手机号码")
    @TableField("phone")
    private String phone;

    @Schema(description = "承租人姓名")
    @TableField("name")
    private String name;

    @Schema(description = "承租人身份证号码")
    @TableField("identification_number")
    private String identificationNumber;

    @Schema(description = "签约公寓id")
    @TableField("apartment_id")
    private Long apartmentId;

    @Schema(description = "签约房间id")
    @TableField("room_id")
    private Long roomId;

    @Schema(description = "租约开始日期")
    @TableField("lease_start_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate leaseStartDate;

    @Schema(description = "租约结束日期")
    @TableField("lease_end_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate leaseEndDate;

    @Schema(description = "租期id")
    @TableField("lease_term_id")
    private Long leaseTermId;

    @Schema(description = "租金（元/月）")
    @TableField("rent")
    private BigDecimal rent;

    @Schema(description = "押金（元）")
    @TableField("deposit")
    private BigDecimal deposit;

    @Schema(description = "支付方式id")
    @TableField("payment_type_id")
    private Long paymentTypeId;

    @Schema(description = "租约状态")
    @TableField("status")
    private LeaseStatus status;

    @Schema(description = "租约来源")
    @TableField("source_type")
    private LeaseSourceType sourceType;

    @Schema(description = "备注信息")
    @TableField("additional_info")
    private String additionalInfo;
}
