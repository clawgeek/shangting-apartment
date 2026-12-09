package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "房间属性名表")
@TableName("attr_key")
public class AttrKey extends BaseEntity {

    @Schema(description = "属性名称，如朝向、楼层、面积")
    @TableField("name")
    private String name;
}
