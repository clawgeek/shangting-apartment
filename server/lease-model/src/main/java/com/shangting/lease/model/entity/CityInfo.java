package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "城市信息表")
@TableName("city_info")
public class CityInfo extends BaseEntity {

    @Schema(description = "城市名称")
    @TableField("name")
    private String name;

    @Schema(description = "所属省份id")
    @TableField("province_id")
    private Long provinceId;
}
