package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "区域信息表")
@TableName("district_info")
public class DistrictInfo extends BaseEntity {

    @Schema(description = "区域名称")
    @TableField("name")
    private String name;

    @Schema(description = "所属城市id")
    @TableField("city_id")
    private Long cityId;
}
