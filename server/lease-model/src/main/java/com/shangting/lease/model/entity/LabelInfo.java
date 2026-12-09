package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.shangting.lease.model.enums.LabelType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "标签信息表")
@TableName("label_info")
public class LabelInfo extends BaseEntity {

    @Schema(description = "标签类型：0 公寓，1 房间")
    @TableField("type")
    private LabelType type;

    @Schema(description = "标签名称")
    @TableField("name")
    private String name;
}
