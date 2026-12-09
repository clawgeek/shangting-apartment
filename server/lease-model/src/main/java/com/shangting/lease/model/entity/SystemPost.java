package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "岗位信息表")
@TableName("system_post")
public class SystemPost extends BaseEntity {

    @Schema(description = "岗位名称")
    @TableField("name")
    private String name;

    @Schema(description = "岗位描述")
    @TableField("description")
    private String description;
}
