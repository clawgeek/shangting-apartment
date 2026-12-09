package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shangting.lease.model.enums.ItemType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "配套信息表")
@TableName("facility_info")
public class FacilityInfo extends BaseEntity {

    @Schema(description = "配套所属对象类型：0 公寓，1 房间")
    @TableField("type")
    private ItemType type;

    @Schema(description = "配套名称")
    @TableField("name")
    private String name;

    @Schema(description = "配套图标")
    @TableField("icon")
    private String icon;
}
