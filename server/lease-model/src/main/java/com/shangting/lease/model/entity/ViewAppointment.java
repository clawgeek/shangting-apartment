package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shangting.lease.model.enums.AppointmentStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "看房预约信息表")
@TableName("view_appointment")
public class ViewAppointment extends BaseEntity {

    @Schema(description = "用户id")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "用户姓名")
    @TableField("name")
    private String name;

    @Schema(description = "用户手机号码")
    @TableField("phone")
    private String phone;

    @Schema(description = "公寓id")
    @TableField("apartment_id")
    private Long apartmentId;

    @Schema(description = "预约时间")
    @TableField("appointment_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime appointmentTime;

    @Schema(description = "备注信息")
    @TableField("additional_info")
    private String additionalInfo;

    @Schema(description = "预约状态")
    @TableField("appointment_status")
    private AppointmentStatus appointmentStatus;
}
