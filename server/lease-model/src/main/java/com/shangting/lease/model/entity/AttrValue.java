package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "房间属性值表")
@TableName("attr_value")
public class AttrValue extends BaseEntity {

    @Schema(description = "属性值，如朝南、10层、35㎡")
    @TableField("name")
    private String name;

    @Schema(description = "所属属性名id")
    @TableField("attr_key_id")
    private Long attrKeyId;
}
