package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shangting.lease.model.enums.ReleaseStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "房间信息表")
@TableName("room_info")
public class RoomInfo extends BaseEntity {

    @Schema(description = "房间号")
    @TableField("room_number")
    private String roomNumber;

    @Schema(description = "租金（元/月）")
    @TableField("rent")
    private BigDecimal rent;

    @Schema(description = "所属公寓id")
    @TableField("apartment_id")
    private Long apartmentId;

    @Schema(description = "是否发布")
    @TableField("is_release")
    private ReleaseStatus isRelease;
}
