package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "省份信息表")
@TableName("province_info")
public class ProvinceInfo extends BaseEntity {

    @Schema(description = "省份名称")
    @TableField("name")
    private String name;
}
